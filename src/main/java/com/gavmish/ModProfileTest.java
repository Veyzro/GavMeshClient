package com.gavmish;

public class ModProfileTest {
    public static void main(String[] args) {

        ModProfileManager manager = new ModProfileManager();

        manager.addProfile(new ModProfile("BedWars"));
        manager.addProfile(new ModProfile("SkyWars"));
        manager.addProfile(new ModProfile("Boxing"));

        System.out.println("\n=== PVP PROFILES ===");
        manager.showProfiles();

        System.out.println("\n=== SELECT PROFILE ===");
        manager.selectProfile(0);

        System.out.println("\n=== ACTIVE PROFILE ===");
        manager.getActiveProfile().showProfile();
    }
}
