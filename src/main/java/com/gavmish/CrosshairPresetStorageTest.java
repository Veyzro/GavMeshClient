package com.gavmish;

public class CrosshairPresetStorageTest {

    public static void main(String[] args) {

        CrosshairPresetManager manager = new CrosshairPresetManager();

        CrosshairSettings bedwars = new CrosshairSettings();
        bedwars.setShape("Cross");
        bedwars.setColor("#00FF00");
        bedwars.setSize(16);

        CrosshairSettings skywars = new CrosshairSettings();
        skywars.setShape("Circle");
        skywars.setColor("#FF0000");
        skywars.setSize(20);

        manager.savePreset("BedWars", bedwars);
        manager.savePreset("SkyWars", skywars);

        CrosshairPresetStorage storage = new CrosshairPresetStorage();

        System.out.println("\n=== SAVING PRESETS ===");
        storage.save(manager.getPresets());

        CrosshairPresetManager recovered = new CrosshairPresetManager();

        System.out.println("\n=== RECOVERING PRESETS ===");
        storage.load(recovered);

        System.out.println("\n=== RECOVERED PRESETS ===");
        recovered.showPresets();

        CrosshairSettings active = new CrosshairSettings();

        System.out.println("\n=== TESTING SKY WARS ===");
        recovered.loadPreset("SkyWars", active);
        active.showSettings();
    }
}
