package com.gavmish;

import java.io.File;

public class CrosshairExporterTest {

    public static void main(String[] args) {

        CrosshairSettings settings = new CrosshairSettings();

        settings.setShape("Circle");
        settings.setColor("#00FF00");
        settings.setSize(20);
        settings.setThickness(4);
        settings.setGap(8);
        settings.setOpacity(85);
        settings.setOutline(true);
        settings.setDynamic(true);

        CrosshairExporter exporter = new CrosshairExporter();

        File file = new File("test-crosshair.gmcross");

        boolean result = exporter.exportToFile(settings, file);

        if (result && file.exists()) {
            System.out.println("TEST PASSED!");
            System.out.println("File: " + file.getAbsolutePath());
        } else {
            System.out.println("TEST FAILED!");
        }
    }
}
