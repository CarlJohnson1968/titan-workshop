package com.titanworkshop;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class TitanWatchItem extends Item {
    public TitanWatchItem(Properties properties) {
        super(properties);
    }

    public static void summon(Level level, Player player, ItemStack watch) {
        if (player.getCooldowns().isOnCooldown(watch)) return;
        if (level instanceof ServerLevel server) {
            // Drops from the sky, a few blocks in front of you
            BlockPos pos = player.blockPosition().relative(player.getDirection(), 5).above(15);
            TitanWorkshop.TITAN.spawn(server, pos, EntitySpawnReason.MOB_SUMMONED);
        }
        player.getCooldowns().addCooldown(watch, 200);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        summon(level, player, player.getItemInHand(hand));
        return InteractionResult.SUCCESS;
    }
}
