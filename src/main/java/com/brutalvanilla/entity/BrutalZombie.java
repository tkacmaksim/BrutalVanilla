package com.brutalvanilla.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.level.Level;

public class BrutalZombie extends Zombie {

    public BrutalZombie(EntityType<? extends Zombie> type, Level level) {
        super(type, level);

        this.getAttribute(
            net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH
        ).setBaseValue(40.0D);

        this.getAttribute(
            net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE
        ).setBaseValue(6.0D);

        this.getAttribute(
            net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED
        ).setBaseValue(0.30D);

        this.setHealth(40.0F);
    }
}
