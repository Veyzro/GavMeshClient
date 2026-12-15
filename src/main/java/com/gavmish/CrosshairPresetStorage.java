package com.gavmish;

import java.io.*;
import java.util.*;

public class CrosshairPresetStorage {

    private final String fileName = "gavmish_crosshair_presets.txt";

    public void save(Map<String, CrosshairSettings> presets) {

        Properties data = new Properties();

        for (Map.Entry<String, CrosshairSettings> entry : presets.entrySet()) {

            String name = entry.getKey();
            CrosshairSettings s = entry.getValue();

            String prefix = "preset." + name + ".";

            data.setProperty(prefix + "shape", s.getShape());
            data.setProperty(prefix + "color", s.getColor());
            data.setProperty(prefix + "size", String.valueOf(s.getSize()));
            data.setProperty(prefix + "thickness", String.valueOf(s.getThickness()));
            data.setProperty(prefix + "gap", String.valueOf(s.getGap()));
            data.setProperty(prefix + "opacity", String.valueOf(s.getOpacity()));
            data.setProperty(prefix + "outline", String.valueOf(s.isOutline()));
            data.setProperty(prefix + "dynamic", String.valueOf(s.isDynamic()));
        }

        try (FileOutputStream output = new FileOutputStream(fileName)) {
            data.store(output, "GAV MISH CROSSHAIR PRESETS");
            System.out.println("All Crosshair Presets Saved!");
        } catch (IOException e) {
            System.out.println("Could not save Presets!");
        }
    }

    public void load(CrosshairPresetManager manager) {

        Properties data = new Properties();
        File file = new File(fileName);

        if (!file.exists()) {
            System.out.println("No saved Presets found.");
            return;
        }

        try (FileInputStream input = new FileInputStream(file)) {

            data.load(input);

            Set<String> names = new TreeSet<>();

            for (String key : data.stringPropertyNames()) {
                if (key.startsWith("preset.")) {
                    String[] parts = key.split("\\.");
                    if (parts.length >= 3) {
                        names.add(parts[1]);
                    }
                }
            }

            for (String name : names) {

                String prefix = "preset." + name + ".";

                CrosshairSettings s = new CrosshairSettings();

                s.setShape(data.getProperty(prefix + "shape", "Cross"));
                s.setColor(data.getProperty(prefix + "color", "#FFFFFF"));
                s.setSize(Integer.parseInt(data.getProperty(prefix + "size", "14")));
                s.setThickness(Integer.parseInt(data.getProperty(prefix + "thickness", "3")));
                s.setGap(Integer.parseInt(data.getProperty(prefix + "gap", "6")));
                s.setOpacity(Integer.parseInt(data.getProperty(prefix + "opacity", "100")));
                s.setOutline(Boolean.parseBoolean(data.getProperty(prefix + "outline", "false")));
                s.setDynamic(Boolean.parseBoolean(data.getProperty(prefix + "dynamic", "false")));

                manager.savePreset(name, s);
            }

            System.out.println("All Crosshair Presets Loaded!");

        } catch (Exception e) {
            System.out.println("Could not load Presets!");
        }
    }
}
