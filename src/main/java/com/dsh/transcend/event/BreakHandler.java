package com.dsh.transcend.event;

import com.dsh.transcend.item.ModItems;
import com.dsh.transcend.network.BreakProgressPayload;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockDropsEvent;

@EventBusSubscriber(modid = "transcendence")
public class BreakHandler {

    public static final java.util.Set<ResourceLocation> HARD_BLOCKS = java.util.Set.of(
            Blocks.BEDROCK, Blocks.END_PORTAL_FRAME, Blocks.END_PORTAL,
            Blocks.NETHER_PORTAL, Blocks.END_GATEWAY, Blocks.BARRIER,
            Blocks.REINFORCED_DEEPSLATE, Blocks.COMMAND_BLOCK,
            Blocks.CHAIN_COMMAND_BLOCK, Blocks.REPEATING_COMMAND_BLOCK,
            Blocks.STRUCTURE_BLOCK, Blocks.JIGSAW
    ).stream().map(b -> BuiltInRegistries.BLOCK.getKey(b)).collect(java.util.stream.Collectors.toUnmodifiableSet());

    // 服务端：收到"挖满10秒"请求后验证并破坏
    // 注意：上下文类型用全限定名，不写 import，1.21.10 中该类位于 registration 包
    public static void handleBreakRequest(BreakProgressPayload payload,
            net.neoforged.neoforge.network.registration.IPatriotContext context) {
        context.enqueueWork(() -> {
            Player player = context.player();
            if (!(player.level() instanceof ServerLevel level)) return;

            BlockPos pos = payload.pos();
            // 防作弊：距离验证
            if (player.distanceToSqr(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5) > 64) return;
            // 手里必须是超越镐
            if (!player.getMainHandItem().is(ModItems.TRANSCEND_PICKAXE.get())) return;
            // 目标必须是设定内方块
            var state = level.getBlockState(pos);
            if (!HARD_BLOCKS.contains(BuiltInRegistries.BLOCK.getKey(state.getBlock()))) return;

            level.destroyBlock(pos, true, player);
            level.playSound(null, pos, SoundEvents.GENERIC_EXPLODE.value(), SoundSource.BLOCKS, 0.6F, 1.2F);
        });
    }

    // 原有逻辑：破坏后的掉落处理
    @SubscribeEvent
    public static void onBlockBreak(BlockDropsEvent event) {
        if (!(event.getLevel() instanceof ServerLevel level)) return;

        var breaker = event.getBreaker();
        if (!(breaker instanceof Player player)) return;
        if (!player.getMainHandItem().is(ModItems.TRANSCEND_PICKAXE.get())) return;

        var block = event.getState().getBlock();
        ResourceLocation id = BuiltInRegistries.BLOCK.getKey(block);
        if (HARD_BLOCKS.contains(id)) {
            event.getDrops().clear();
            var item = block.asItem();
            if (item != net.minecraft.world.item.Items.AIR) {
                event.getDrops().add(new net.minecraft.world.entity.item.ItemEntity(
                        level, event.getPos().getX() + 0.5,
                        event.getPos().getY() + 0.5, event.getPos().getZ() + 0.5,
                        new net.minecraft.world.item.ItemStack(item)));
            }
        }
    }
}
