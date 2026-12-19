package com.dsh.transcend.event;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.player.Player;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockDropsEvent;
import com.dsh.transcend.item.ModItems;

import java.util.Set;
import java.util.stream.Collectors;

@EventBusSubscriber(modid = "transcendence")
public class BreakHandler {

    private static final Set<ResourceLocation> HARD_BLOCKS = Set.of(
        Blocks.BEDROCK, Blocks.END_PORTAL_FRAME, Blocks.END_PORTAL,
        Blocks.NETHER_PORTAL, Blocks.END_GATEWAY, Blocks.BARRIER,
        Blocks.REINFORCED_DEEPSLATE, Blocks.COMMAND_BLOCK,
        Blocks.CHAIN_COMMAND_BLOCK, Blocks.REPEATING_COMMAND_BLOCK,
        Blocks.STRUCTURE_BLOCK, Blocks.JIGSAW
    ).stream().map(b -> BuiltInRegistries.BLOCK.getKey(b)).collect(Collectors.toUnmodifiableSet());

    @SubscribeEvent event.getPos().getY() + 
                        0.5, 
                        event.getPos().getZ() + 
                        0.5, new 
                        net.minecraft.world.item.ItemStack(item)));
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
                event.getDrops().add(new net.minecraft.world.item.ItemEntity(
                        level, event.getPos().getX() + 0.5,
                        event.getPos().getY() + 0.5, event.getPos().getZ() + 0.5,
                        new net.minecraft.world.item.ItemStack(item)));
            }
        }
    }
}
