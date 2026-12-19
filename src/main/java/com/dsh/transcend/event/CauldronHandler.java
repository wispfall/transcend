package com.dsh.transcend.event;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

@EventBusSubscriber(modid = "transcendence")
public class CauldronHandler {

    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        Level level = event.getLevel();
        BlockPos pos = event.getPos();
        BlockState state = level.getBlockState(pos);

        // 只处理装水的炼药锅（空锅水量为 0，忽略）
        if (state.getBlock() != Blocks.WATER_CAULDRON) return;
        int water = state.getValue(LayeredCauldronBlock.LEVEL);

        ItemStack held = event.getItemStack();
        if (!held.is(Items.OBSIDIAN)) return;

        Player player = event.getEntity();

        if (!level.isClientSide()) {
            ServerLevel server = (ServerLevel) level;

            // 1. 消耗一格水：剩 0 格则退化为空炼药锅
            if (water <= 1) {
                level.setBlock(pos, Blocks.CAULDRON.defaultBlockState(), 3);
            } else {
                level.setBlock(pos, state.setValue(LayeredCauldronBlock.LEVEL, water - 1), 3);
            }

            // 2. 消耗一个黑曜石（创造模式不扣）
            if (!player.getAbilities().instabuild) {
                held.shrink(1);
            }

            // 3. 给出哭泣的黑曜石
            if (!player.getInventory().add(new ItemStack(Items.CRYING_OBSIDIAN))) {
                level.addFreshEntity(new ItemEntity(level,
                        pos.getX() + 0.5, pos.getY() + 1.0, pos.getZ() + 0.5,
                        new ItemStack(Items.CRYING_OBSIDIAN)));
            }

            // 4. 音效 + 水花特效
            level.playSound(null, pos, SoundEvents.GENERIC_EXTINGUISH_FIRE, SoundSource.BLOCKS, 0.8F, 1.0F);
            server.sendParticles(ParticleTypes.SPLASH,
                    pos.getX() + 0.5, pos.getY() + 1.0, pos.getZ() + 0.5,
                    10, 0.2, 0.3, 0.2, 0.05);
        }

        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.SUCCESS);
    }
}
