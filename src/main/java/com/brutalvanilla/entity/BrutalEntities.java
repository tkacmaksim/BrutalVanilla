package com.brutalvanilla.entity;

import com.brutalvanilla.BrutalVanilla;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class BrutalEntities {

    public static final DeferredRegister<EntityType<?» ENTITY_TYPES =
            DeferredRegister.create(
                    ForgeRegistries.ENTITY_TYPES,
                    BrutalVanilla.MOD_ID
            );

    public static final RegistryObject<EntityType<BrutalZombie» BRUTAL_ZOMBIE =
            ENTITY_TYPES.register("brutal_zombie",
                    () -> EntityType.Builder
                            .of(BrutalZombie::new, MobCategory.MONSTER)
                            .sized(0.6F, 1.95F)
                            .build("brutal_zombie")
            );
}
