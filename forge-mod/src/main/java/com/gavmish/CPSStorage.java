package com.gavmish;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Properties;

public class CPSStorage {

    private final String fileName = "gavmish_cps.properties";

    public boolean save(CPSSettings settings) {
        Properties data = new Properties();

        data.setProperty("enabled", String.valueOf(settings.isEnabled()));
        data.setProperty("showLeftCPS", String.valueOf(settings.isShowLeftCPS()));
        data.setProperty("showRightCPS", String.valueOf(settings.isShowRightCPS()));
        data.setProperty("textColor", settings.getTextColor());
        data.setProperty("backgroundColor", settings.getBackgroundColor());
        data.setProperty("textSize", String.valueOf(settings.getTextSize()));
        data.setProperty("opacity", String.valueOf(settings.getOpacity()));
        data.setProperty("displayMode", settings.getDisplayMode());

        try (FileOutputStream output = new FileOutputStream(fileName)) {
            data.store(output, "GAV MISH CPS SETTINGS");
            System.out.println("CPS settings saved!");
            return true;
        } catch (Exception e) {
            System.out.println("Could not save CPS settings!");
            return false;
        }
    }

    public boolean load(CPSSettings settings) {
        Properties data = new Properties();

        try (FileInputStream input = new FileInputStream(fileName)) {
            data.load(input);

            settings.setEnabled(Boolean.parseBoolean(data.getProperty("enabled", "true")));
            settings.setShowLeftCPS(Boolean.parseBoolean(data.getProperty("showLeftCPS", "true")));
            settings.setShowRightCPS(Boolean.parseBoolean(data.getProperty("showRightCPS", "true")));
            settings.setTextColor(data.getProperty("textColor", "#FFFFFF"));
            settings.setBackgroundColor(data.getProperty("backgroundColor", "#000000"));
            settings.setTextSize(Integer.parseInt(data.getProperty("textSize", "14")));
            settings.setOpacity(Integer.parseInt(data.getProperty("opacity", "85")));
            settings.setDisplayMode(data.getProperty("displayMode", "Both"));

            System.out.println("CPS settings loaded!");
            return true;

        } catch (Exception e) {
            System.out.println("No valid saved CPS settings found.");
            return false;
        }
    }
}
