package com.gavmish;

public class KeystrokesSettings {

    private boolean enabled = true;
    private boolean showWASD = true;
    private boolean showSpace = true;
    private boolean showShift = true;
    private boolean showCtrl = true;

    private String normalColor = "#FFFFFF";
    private String pressedColor = "#00FF00";

    private int keySize = 24;
    private int keySpacing = 3;
    private int opacity = 100;

    public void setEnabled(boolean value) {
        enabled = value;
    }

    public void setShowWASD(boolean value) {
        showWASD = value;
    }

    public void setShowSpace(boolean value) {
        showSpace = value;
    }

    public void setShowShift(boolean value) {
        showShift = value;
    }

    public void setShowCtrl(boolean value) {
        showCtrl = value;
    }

    public void setNormalColor(String color) {
        if (color != null && color.matches("#[0-9A-Fa-f]{6}")) {
            normalColor = color;
        }
    }

    public void setPressedColor(String color) {
        if (color != null && color.matches("#[0-9A-Fa-f]{6}")) {
            pressedColor = color;
        }
    }

    public void setKeySize(int value) {
        keySize = Math.max(12, Math.min(60, value));
    }

    public void setKeySpacing(int value) {
        keySpacing = Math.max(0, Math.min(15, value));
    }

    public void setOpacity(int value) {
        opacity = Math.max(10, Math.min(100, value));
    }

    public boolean isEnabled() { return enabled; }
    public boolean isShowWASD() { return showWASD; }
    public boolean isShowSpace() { return showSpace; }
    public boolean isShowShift() { return showShift; }
    public boolean isShowCtrl() { return showCtrl; }

    public String getNormalColor() { return normalColor; }
    public String getPressedColor() { return pressedColor; }

    public int getKeySize() { return keySize; }
    public int getKeySpacing() { return keySpacing; }
    public int getOpacity() { return opacity; }

    public void showSettings() {
        System.out.println("=== GAV MISH KEYSTROKES ===");
        System.out.println("Enabled: " + enabled);
        System.out.println("WASD: " + showWASD);
        System.out.println("Space: " + showSpace);
        System.out.println("Shift: " + showShift);
        System.out.println("Ctrl: " + showCtrl);
        System.out.println("Normal Color: " + normalColor);
        System.out.println("Pressed Color: " + pressedColor);
        System.out.println("Key Size: " + keySize);
        System.out.println("Key Spacing: " + keySpacing);
        System.out.println("Opacity: " + opacity);
    }
}
