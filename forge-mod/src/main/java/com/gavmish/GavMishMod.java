package com.gavmish;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;

@Mod(
    modid = GavMishMod.MODID,
    name = GavMishMod.NAME,
    version = GavMishMod.VERSION
)
public class GavMishMod {

    public static final String MODID = "gavmishclient";
    public static final String NAME = "GAV MISH CLIENT";
    public static final String VERSION = "1.0.0";

    @EventHandler
    public void init(FMLInitializationEvent event) {

        ClientCore core = ClientCore.getInstance();
        core.initialize();

        System.out.println("GAV MISH CLIENT CONNECTED TO MINECRAFT 1.8.9!");
    }
}
