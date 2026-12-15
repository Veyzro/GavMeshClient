package com.gavmish;

import java.io.File;
import java.io.FileOutputStream;
import java.util.Properties;

public class CrosshairExporter {

    public boolean exportToFile(CrosshairSettings settings, File file) {
        if (settings == null || file == null) {
            System.out.println("Invalid export data!");
            return false;
        }

        Properties data = new Properties();

        data.setProperty("formatVersion", "1");
        data.setProperty("shape", settings.getShape());
        data.setProperty("color", settings.getColor());
        data.setProperty("size", String.valueOf(settings.getSize()));
        data.setProperty("thickness", String.valueOf(settings.getThickness()));
        data.setProperty("gap", String.valueOf(settings.getGap()));
        data.setProperty("opacity", String.valueOf(settings.getOpacity()));
        data.setProperty("outline", String.valueOf(settings.isOutline()));
        data.setProperty("dynamic", String.valueOf(settings.isDynamic()));

        try (FileOutputStream output = new FileOutputStream(file)) {
            data.store(output, "GAV MISH CROSSHAIR EXPORT");
            System.out.println("Crosshair exported successfully!");
            return true;
        } catch (Exception e) {
            System.out.println("Export failed: " + e.getMessage());
            return false;
        }
    }
}
