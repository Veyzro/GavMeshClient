package com.gavmish;

public class FPSDisplayController {

    public String buildDisplay(
            FPSSettings settings,
            int currentFps) {

        if (settings == null || !settings.isEnabled()) {
            return "";
        }

        return "FPS: " + Math.max(0, currentFps);
    }
}
