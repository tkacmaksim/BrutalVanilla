package com.brutalvanilla;

import com.brutalvanilla.entity.BrutalEntities;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(BrutalVanilla.MOD_ID)
public class BrutalVanilla {

    public static final String MOD_ID = "brutalvanilla";

    public BrutalVanilla() {

        IEventBus modEventBus =
                FMLJavaModLoadingContext.get().getModEventBus();

        BrutalEntities.ENTITY_TYPES.register(modEventBus);

        System.out.println("Brutal Vanilla is ready!");
    }
}
