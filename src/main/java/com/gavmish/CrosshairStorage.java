package com.gavmish;

import java.io.*;
import java.util.Properties;

public class CrosshairStorage {

    private final String fileName = "gavmish_crosshair.properties";

    public void save(CrosshairSettings settings) {
        Properties data = new Properties();

        data.setProperty("shape", settings.getShape());
        data.setProperty("color", settings.getColor());
        data.setProperty("size", String.valueOf(settings.getSize()));
        data.setProperty("thickness", String.valueOf(settings.getThickness()));
        data.setProperty("gap", String.valueOf(settings.getGap()));
        data.setProperty("opacity", String.valueOf(settings.getOpacity()));
        data.setProperty("outline", String.valueOf(settings.isOutline()));
        data.setProperty("dynamic", String.valueOf(settings.isDynamic()));

        try (FileOutputStream output = new FileOutputStream(fileName)) {
            data.store(output, "GAV MISH CROSSHAIR");
            System.out.println("Crosshair Saved!");
        } catch (IOException e) {
            System.out.println("Could not save Crosshair!");
        }
    }

    public void load(CrosshairSettings settings) {
        File file = new File(fileName);

        if (!file.exists()) {
            System.out.println("No saved Crosshair found.");
            return;
        }

        Properties data = new Properties();

        try (FileInputStream input = new FileInputStream(file)) {
            data.load(input);

            settings.setShape(data.getProperty("shape", "Cross"));
            settings.setColor(data.getProperty("color", "#FFFFFF"));
            settings.setSize(Integer.parseInt(data.getProperty("size", "14")));
            settings.setThickness(Integer.parseInt(data.getProperty("thickness", "3")));
            settings.setGap(Integer.parseInt(data.getProperty("gap", "6")));
            settings.setOpacity(Integer.parseInt(data.getProperty("opacity", "100")));
            settings.setOutline(Boolean.parseBoolean(data.getProperty("outline", "false")));
            settings.setDynamic(Boolean.parseBoolean(data.getProperty("dynamic", "false")));

            System.out.println("Crosshair Loaded!");

        } catch (Exception e) {
            System.out.println("Could not load Crosshair!");
        }
    }
}
