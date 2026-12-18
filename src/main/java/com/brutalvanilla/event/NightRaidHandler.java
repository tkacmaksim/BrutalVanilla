package com.brutalvanilla.event;

import com.brutalvanilla.BrutalVanilla;
import com.brutalvanilla.entity.BrutalEntities;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;

import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Random;

@Mod.EventBusSubscriber(
    modid = BrutalVanilla.MOD_ID,
    bus = Mod.EventBusSubscriber.Bus.FORGE
)
public class NightRaidHandler {

    private static final Random RANDOM = new Random();

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {

        if (event.phase != TickEvent.Phase.END) return;
        if (!(event.player instanceof ServerPlayer player)) return;
        if (player.isCreative() || player.isSpectator()) return;

        ServerLevel level = player.serverLevel();

        if (level.dimension() != Level.OVERWORLD) return;
        if (level.getDifficulty() == Difficulty.PEACEFUL) return;
        if (player.tickCount % 200 != 0) return;

        long time = level.getDayTime() % 24000;

        if (time < 13000 || time > 23000) return;

        long day = level.getDayTime() / 24000;

        if (player.getPersistentData()
                .getLong("bv_last_raid") == day + 1) {
            return;
        }

        player.getPersistentData().putLong(
            "bv_last_raid", day + 1
        );

        spawnRaid(level, player);
    }

    private static void spawnRaid(
        ServerLevel level,
        ServerPlayer player
    ) {

        int count = 3 + RANDOM.nextInt(3);

        if (level.getDifficulty() == Difficulty.HARD) {
            count += 2;
        }

        BlockPos center = player.blockPosition();

        for (int i = 0; i < count; i++) {

            int x = center.getX() + RANDOM.nextInt(25) - 12;
            int z = center.getZ() + RANDOM.nextInt(25) - 12;

            BlockPos pos = level.getHeightmapPos(
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                new BlockPos(x, center.getY(), z)
            );

            if (!level.isEmptyBlock(pos)) continue;
            if (!level.getBlockState(pos.below()).blocksMotion()) continue;
            if (!level.getWorldBorder().isWithinBounds(pos)) continue;

            Zombie zombie;

            if (RANDOM.nextInt(100) < 20) {
                zombie = BrutalEntities.BRUTAL_ZOMBIE.get().create(level);
            } else {
                zombie = EntityType.ZOMBIE.create(level);
            }

            if (zombie == null) continue;

            zombie.moveTo(
                pos.getX() + 0.5,
                pos.getY(),
                pos.getZ() + 0.5,
                RANDOM.nextFloat() * 360,
                0
            );

            level.addFreshEntity(zombie);
            zombie.setTarget(player);
        }
    }
}
