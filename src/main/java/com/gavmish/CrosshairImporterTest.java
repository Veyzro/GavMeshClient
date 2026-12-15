package com.gavmish;

import java.io.File;

public class CrosshairImporterTest {

    public static void main(String[] args) {

        CrosshairSettings settings = new CrosshairSettings();

        CrosshairImporter importer = new CrosshairImporter();

        File file = new File("test-crosshair.gmcross");

        boolean result = importer.importFromFile(file, settings);

        if (result) {
            System.out.println("IMPORT TEST PASSED!");
            settings.showSettings();
        } else {
            System.out.println("IMPORT TEST FAILED!");
        }
    }
}
