package com.gavmish;

import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.util.Properties;

public class SettingsManager {

    private final String fileName = "gavmish.properties";

    public void save(ClientSettings settings) {
        Properties properties = new Properties();

        properties.setProperty("showFPS", String.valueOf(settings.showFPS));
        properties.setProperty("showPing", String.valueOf(settings.showPing));
        properties.setProperty("motionBlur", String.valueOf(settings.motionBlur));
        properties.setProperty("hurtCamera", String.valueOf(settings.hurtCamera));
        properties.setProperty("themeColor", settings.themeColor);

        try (FileOutputStream output = new FileOutputStream(fileName)) {
            properties.store(output, "GAV MISH CLIENT SETTINGS");
            System.out.println("Settings saved!");
        } catch (Exception e) {
            System.out.println("Could not save settings!");
        }
    }

    public void load(ClientSettings settings) {
        Properties properties = new Properties();

        try (FileInputStream input = new FileInputStream(fileName)) {
            properties.load(input);

            settings.showFPS = Boolean.parseBoolean(properties.getProperty("showFPS", "true"));
            settings.showPing = Boolean.parseBoolean(properties.getProperty("showPing", "true"));
            settings.motionBlur = Boolean.parseBoolean(properties.getProperty("motionBlur", "false"));
            settings.hurtCamera = Boolean.parseBoolean(properties.getProperty("hurtCamera", "true"));
            settings.themeColor = properties.getProperty("themeColor", "Blue");

            System.out.println("Settings loaded!");
        } catch (Exception e) {
            System.out.println("No saved settings found.");
        }
    }
}
