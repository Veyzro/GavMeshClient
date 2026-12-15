package com.gavmish;

import java.io.File;

public class CrosshairStudioIntegrationTest {

    public static void main(String[] args) {

        System.out.println("=== CROSSHAIR INTEGRATION TEST ===");

        try {
            CrosshairSettings settings = new CrosshairSettings();

            settings.setShape("Circle");
            settings.setColor("#00FF00");
            settings.setSize(20);
            settings.setThickness(4);
            settings.setGap(8);
            settings.setOpacity(85);
            settings.setOutline(true);
            settings.setDynamic(true);

            File file = File.createTempFile("gavmish-", ".gmcross");

            CrosshairExporter exporter = new CrosshairExporter();

            if (!exporter.exportToFile(settings, file)) {
                throw new RuntimeException("Export failed!");
            }

            CrosshairSettings imported = new CrosshairSettings();

            CrosshairImporter importer = new CrosshairImporter();

            if (!importer.importFromFile(file, imported)) {
                throw new RuntimeException("Import failed!");
            }

            if (!"Circle".equals(imported.getShape()) ||
                !"#00FF00".equals(imported.getColor()) ||
                imported.getSize() != 20 ||
                imported.getThickness() != 4 ||
                imported.getGap() != 8 ||
                imported.getOpacity() != 85 ||
                !imported.isOutline() ||
                !imported.isDynamic()) {

                throw new RuntimeException("Settings mismatch!");
            }

            file.delete();

            System.out.println("ALL CROSSHAIR CHECKS PASSED!");

        } catch (Exception e) {
            System.out.println("INTEGRATION TEST FAILED!");
            e.printStackTrace();
        }
    }
}
