package com.gavmish;

public class CPSSettings {

    private boolean enabled = true;
    private boolean showLeftCPS = true;
    private boolean showRightCPS = true;

    private String textColor = "#FFFFFF";
    private String backgroundColor = "#000000";

    private int textSize = 14;
    private int opacity = 85;

    private String displayMode = "Both";

    public void setEnabled(boolean value) {
        enabled = value;
    }

    public void setShowLeftCPS(boolean value) {
        showLeftCPS = value;
    }

    public void setShowRightCPS(boolean value) {
        showRightCPS = value;
    }

    public void setTextColor(String color) {
        if (color != null && color.matches("#[0-9A-Fa-f]{6}")) {
            textColor = color;
        }
    }

    public void setBackgroundColor(String color) {
        if (color != null && color.matches("#[0-9A-Fa-f]{6}")) {
            backgroundColor = color;
        }
    }

    public void setTextSize(int value) {
        textSize = Math.max(8, Math.min(36, value));
    }

    public void setOpacity(int value) {
        opacity = Math.max(10, Math.min(100, value));
    }

    public void setDisplayMode(String mode) {
        if ("Both".equals(mode) ||
            "Left".equals(mode) ||
            "Right".equals(mode)) {
            displayMode = mode;
        }
    }

    public boolean isEnabled() { return enabled; }
    public boolean isShowLeftCPS() { return showLeftCPS; }
    public boolean isShowRightCPS() { return showRightCPS; }

    public String getTextColor() { return textColor; }
    public String getBackgroundColor() { return backgroundColor; }

    public int getTextSize() { return textSize; }
    public int getOpacity() { return opacity; }

    public String getDisplayMode() { return displayMode; }

    public void showSettings() {
        System.out.println("=== GAV MISH CPS SETTINGS ===");
        System.out.println("Enabled: " + enabled);
        System.out.println("Left CPS: " + showLeftCPS);
        System.out.println("Right CPS: " + showRightCPS);
        System.out.println("Text Color: " + textColor);
        System.out.println("Background Color: " + backgroundColor);
        System.out.println("Text Size: " + textSize);
        System.out.println("Opacity: " + opacity);
        System.out.println("Display Mode: " + displayMode);
    }
}
