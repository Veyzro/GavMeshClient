package com.gavmish;

import java.util.LinkedHashMap;
import java.util.Map;

public class CrosshairPresetManager {

    private final Map<String, CrosshairSettings> presets =
            new LinkedHashMap<>();

    public void savePreset(String name, CrosshairSettings settings) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Invalid preset name!");
            return;
        }

        CrosshairSettings copy = new CrosshairSettings();

        copy.setShape(settings.getShape());
        copy.setColor(settings.getColor());
        copy.setSize(settings.getSize());
        copy.setThickness(settings.getThickness());
        copy.setGap(settings.getGap());
        copy.setOpacity(settings.getOpacity());
        copy.setOutline(settings.isOutline());
        copy.setDynamic(settings.isDynamic());

        presets.put(name, copy);
        System.out.println("Preset Saved: " + name);
    }

    public boolean loadPreset(String name, CrosshairSettings target) {
        CrosshairSettings saved = presets.get(name);

        if (saved == null) {
            System.out.println("Preset Not Found!");
            return false;
        }

        target.setShape(saved.getShape());
        target.setColor(saved.getColor());
        target.setSize(saved.getSize());
        target.setThickness(saved.getThickness());
        target.setGap(saved.getGap());
        target.setOpacity(saved.getOpacity());
        target.setOutline(saved.isOutline());
        target.setDynamic(saved.isDynamic());

        System.out.println("Preset Loaded: " + name);
        return true;
    }

    public void showPresets() {
        System.out.println("=== CROSSHAIR PRESETS ===");

        for (String name : presets.keySet()) {
            System.out.println("- " + name);
        }
    }

    public boolean deletePreset(String name) {
        if (presets.remove(name) != null) {
            System.out.println("Preset Deleted: " + name);
            return true;
        }

        System.out.println("Preset Not Found!");
        return false;
    }

    public Map<String, CrosshairSettings> getPresets() {
        return new LinkedHashMap<>(presets);
    }
}
