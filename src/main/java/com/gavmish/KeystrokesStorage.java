package com.gavmish;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Properties;

public class KeystrokesStorage {

    private final String fileName = "gavmish_keystrokes.properties";

    public boolean save(KeystrokesSettings settings) {
        Properties data = new Properties();

        data.setProperty("enabled", String.valueOf(settings.isEnabled()));
        data.setProperty("showWASD", String.valueOf(settings.isShowWASD()));
        data.setProperty("showSpace", String.valueOf(settings.isShowSpace()));
        data.setProperty("showShift", String.valueOf(settings.isShowShift()));
        data.setProperty("showCtrl", String.valueOf(settings.isShowCtrl()));

        data.setProperty("normalColor", settings.getNormalColor());
        data.setProperty("pressedColor", settings.getPressedColor());

        data.setProperty("keySize", String.valueOf(settings.getKeySize()));
        data.setProperty("keySpacing", String.valueOf(settings.getKeySpacing()));
        data.setProperty("opacity", String.valueOf(settings.getOpacity()));

        try (FileOutputStream output = new FileOutputStream(fileName)) {
            data.store(output, "GAV MISH KEYSTROKES SETTINGS");
            System.out.println("Keystrokes settings saved!");
            return true;
        } catch (Exception e) {
            System.out.println("Could not save Keystrokes settings!");
            return false;
        }
    }

    public boolean load(KeystrokesSettings settings) {
        Properties data = new Properties();

        try (FileInputStream input = new FileInputStream(fileName)) {
            data.load(input);

            settings.setEnabled(Boolean.parseBoolean(
                data.getProperty("enabled", "true")));

            settings.setShowWASD(Boolean.parseBoolean(
                data.getProperty("showWASD", "true")));

            settings.setShowSpace(Boolean.parseBoolean(
                data.getProperty("showSpace", "true")));

            settings.setShowShift(Boolean.parseBoolean(
                data.getProperty("showShift", "true")));

            settings.setShowCtrl(Boolean.parseBoolean(
                data.getProperty("showCtrl", "true")));

            settings.setNormalColor(
                data.getProperty("normalColor", "#FFFFFF"));

            settings.setPressedColor(
                data.getProperty("pressedColor", "#00FF00"));

            settings.setKeySize(Integer.parseInt(
                data.getProperty("keySize", "24")));

            settings.setKeySpacing(Integer.parseInt(
                data.getProperty("keySpacing", "3")));

            settings.setOpacity(Integer.parseInt(
                data.getProperty("opacity", "100")));

            System.out.println("Keystrokes settings loaded!");
            return true;

        } catch (Exception e) {
            System.out.println("No valid saved Keystrokes settings found.");
            return false;
        }
    }
}
