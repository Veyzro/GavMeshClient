package com.gavmish;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class CrosshairImporter {

    public boolean importFromFile(File file, CrosshairSettings target) {

        if (file == null || target == null || !file.isFile()) {
            System.out.println("Invalid import file!");
            return false;
        }

        Properties data = new Properties();

        try (FileInputStream input = new FileInputStream(file)) {
            data.load(input);
        } catch (Exception e) {
            System.out.println("Could not read file!");
            return false;
        }

        try {
            if (!"1".equals(data.getProperty("formatVersion"))) {
                return fail();
            }

            String shape = data.getProperty("shape");
            String color = data.getProperty("color");

            int size = Integer.parseInt(data.getProperty("size"));
            int thickness = Integer.parseInt(data.getProperty("thickness"));
            int gap = Integer.parseInt(data.getProperty("gap"));
            int opacity = Integer.parseInt(data.getProperty("opacity"));

            String outlineText = data.getProperty("outline");
            String dynamicText = data.getProperty("dynamic");

            if (!"Cross".equals(shape) &&
                !"Circle".equals(shape) &&
                !"Dot".equals(shape) &&
                !"Square".equals(shape)) {
                return fail();
            }

            if (color == null || !color.matches("#[0-9A-Fa-f]{6}")) {
                return fail();
            }

            if (size < 4 || size > 36 ||
                thickness < 1 || thickness > 8 ||
                gap < 0 || gap > 18 ||
                opacity < 10 || opacity > 100) {
                return fail();
            }

            if (!"true".equals(outlineText) && !"false".equals(outlineText)) {
                return fail();
            }

            if (!"true".equals(dynamicText) && !"false".equals(dynamicText)) {
                return fail();
            }

            target.setShape(shape);
            target.setColor(color);
            target.setSize(size);
            target.setThickness(thickness);
            target.setGap(gap);
            target.setOpacity(opacity);
            target.setOutline(Boolean.parseBoolean(outlineText));
            target.setDynamic(Boolean.parseBoolean(dynamicText));

            System.out.println("Crosshair imported successfully!");
            return true;

        } catch (Exception e) {
            return fail();
        }
    }

    private boolean fail() {
        System.out.println("Invalid crosshair data!");
        return false;
    }
}
