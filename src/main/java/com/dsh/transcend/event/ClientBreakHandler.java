package com.dsh.transcend.event;

import com.dsh.transcend.item.ModItems;
import com.dsh.transcend.network.BreakProgressPayload;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;

@EventBusSubscriber(modid = "transcendence", value = Dist.CLIENT)
public class ClientBreakHandler {

    private static final int HOLD_TICKS = 200; // 10秒
    private static final int BREAKER_ID = 12345;
    private static int progress = 0;
    private static BlockPos target = null;

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null || mc.levelRenderer == null) return;

        boolean valid = mc.options.keyAttack.isDown()
                && mc.hitResult instanceof BlockHitResult
                && mc.player.getMainHandItem().is(ModItems.TRANSCEND_PICKAXE.get());

        BlockPos pos = null;
        if (valid) {
            pos = ((BlockHitResult) mc.hitResult).getBlockPos();
            valid = BreakHandler.HARD_BLOCKS.contains(
                    net.minecraft.core.registries.BuiltInRegistries.BLOCK
                            .getKey(mc.level.getBlockState(pos).getBlock()));
        }

        if (!valid) {
            reset(mc);
            return;
        }

        if (!pos.equals(target)) {
            reset(mc);
            target = pos;
        }

        progress++;
        mc.player.swing(InteractionHand.MAIN_HAND);

        // 裂纹特效 0~9 阶段
        int stage = (int) ((double) progress / HOLD_TICKS * 10.0);
        mc.levelRenderer.destroyBlockProgress(BREAKER_ID, pos, Math.min(stage, 9));

        if (progress >= HOLD_TICKS) {
            PacketDistributor.sendToServer(new BreakProgressPayload(pos));
            reset(mc);
        }
    }

    private static void reset(Minecraft mc) {
        if (target != null && mc.levelRenderer != null) {
            mc.levelRenderer.destroyBlockProgress(BREAKER_ID, target, -1);
        }
        progress = 0;
        target = null;
    }
}
