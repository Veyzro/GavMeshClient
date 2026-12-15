package com.gavmish;

public class ClientCoreIntegrationTest {

    public static void main(String[] args) {

        ClientCore core = ClientCore.getInstance();

        core.initialize();

        ModProfileManager manager = core.getModProfileManager();

        if (manager.getProfiles().isEmpty()) {
            manager.addProfile(new ModProfile("BedWars"));
            manager.addProfile(new ModProfile("SkyWars"));
            manager.addProfile(new ModProfile("Boxing"));
        }

        System.out.println("\n=== GAV MISH PVP PROFILES ===");

        manager.showProfiles();

        System.out.println("\nIntegration Test Completed!");
    }
}
