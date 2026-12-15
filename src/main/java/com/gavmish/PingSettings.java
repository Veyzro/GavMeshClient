package com.gavmish;

public class PingSettings {

    private boolean enabled = true;
    private String textColor = "#FFFFFF";
    private int textSize = 14;
    private int opacity = 100;

    public void setEnabled(boolean value) {
        enabled = value;
    }

    public void setTextColor(String color) {
        if (color != null &&
            color.matches("#[0-9A-Fa-f]{6}")) {
            textColor = color;
        }
    }

    public void setTextSize(int value) {
        textSize = Math.max(8, Math.min(36, value));
    }

    public void setOpacity(int value) {
        opacity = Math.max(10, Math.min(100, value));
    }

    public boolean isEnabled() {
        return enabled;
    }

    public String getTextColor() {
        return textColor;
    }

    public int getTextSize() {
        return textSize;
    }

    public int getOpacity() {
        return opacity;
    }

    public void showSettings() {
        System.out.println("=== PING SETTINGS ===");
        System.out.println("Enabled: " + enabled);
        System.out.println("Text Color: " + textColor);
        System.out.println("Text Size: " + textSize);
        System.out.println("Opacity: " + opacity);
    }
}
