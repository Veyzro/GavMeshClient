package com.gavmish;

public class ModProfileStorageTest {
    public static void main(String[] args) {

        ModProfileManager manager = new ModProfileManager();
        ModProfileStorage storage = new ModProfileStorage();

        ModProfile bedwars = new ModProfile("BedWars");
        bedwars.toggleSprint = true;
        bedwars.crosshairColor = "Red";

        manager.addProfile(bedwars);
        manager.addProfile(new ModProfile("SkyWars"));
        manager.addProfile(new ModProfile("Boxing"));

        storage.save(manager.getProfiles());

        ModProfileManager loadedManager = new ModProfileManager();
        storage.load(loadedManager);

        System.out.println("\n=== RECOVERED PVP PROFILES ===");
        loadedManager.showProfiles();

        System.out.println("\n=== RECOVERED BEDWARS SETTINGS ===");
        loadedManager.getProfiles().get(0).showProfile();
    }
}
