package com.gavmish;

public class CrosshairPresetTest {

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

        CrosshairSettings boxing = new CrosshairSettings();
        boxing.setShape("Dot");
        boxing.setColor("#00FFFF");
        boxing.setSize(10);

        manager.savePreset("BedWars", bedwars);
        manager.savePreset("SkyWars", skywars);
        manager.savePreset("Boxing", boxing);

        System.out.println("\n=== ALL PRESETS ===");
        manager.showPresets();

        CrosshairSettings active = new CrosshairSettings();

        System.out.println("\n=== LOADING SKY WARS ===");
        manager.loadPreset("SkyWars", active);
        active.showSettings();

        System.out.println("\n=== DELETING BOXING ===");
        manager.deletePreset("Boxing");

        System.out.println("\n=== FINAL PRESETS ===");
        manager.showPresets();
    }
}
