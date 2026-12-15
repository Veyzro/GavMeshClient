package com.gavmish;

public class CrosshairSettings {

    private String shape = "Cross";
    private String color = "#FFFFFF";

    private int size = 14;
    private int thickness = 3;
    private int gap = 6;
    private int opacity = 100;

    private boolean outline = false;
    private boolean dynamic = false;

    public void setShape(String shape) { this.shape = shape; }
    public void setColor(String color) { this.color = color; }

    public void setSize(int size) {
        this.size = Math.max(4, Math.min(36, size));
    }

    public void setThickness(int thickness) {
        this.thickness = Math.max(1, Math.min(8, thickness));
    }

    public void setGap(int gap) {
        this.gap = Math.max(0, Math.min(18, gap));
    }

    public void setOpacity(int opacity) {
        this.opacity = Math.max(10, Math.min(100, opacity));
    }

    public void setOutline(boolean outline) { this.outline = outline; }
    public void setDynamic(boolean dynamic) { this.dynamic = dynamic; }

    public String getShape() { return shape; }
    public String getColor() { return color; }
    public int getSize() { return size; }
    public int getThickness() { return thickness; }
    public int getGap() { return gap; }
    public int getOpacity() { return opacity; }
    public boolean isOutline() { return outline; }
    public boolean isDynamic() { return dynamic; }

    public void showSettings() {
        System.out.println("=== GAV MISH CROSSHAIR ===");
        System.out.println("Shape: " + shape);
        System.out.println("Color: " + color);
        System.out.println("Size: " + size);
        System.out.println("Thickness: " + thickness);
        System.out.println("Gap: " + gap);
        System.out.println("Opacity: " + opacity + "%");
        System.out.println("Outline: " + outline);
        System.out.println("Dynamic: " + dynamic);
    }
}
