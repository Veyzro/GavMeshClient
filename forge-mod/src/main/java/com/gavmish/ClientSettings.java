package com.gavmish;

public class ClientSettings {
    public boolean showFPS = true;
    public boolean showPing = true;
    public boolean motionBlur = false;
    public boolean hurtCamera = true;
    public String themeColor = "Blue";

    public void enableMotionBlur() {
        motionBlur = true;
    }

    public void disableMotionBlur() {
        motionBlur = false;
    }
}
