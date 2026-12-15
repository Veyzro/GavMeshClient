package com.gavmish;

public class PingDisplayController {

    public String buildDisplay(
            PingSettings settings,
            int currentPing) {

        if (settings == null || !settings.isEnabled()) {
            return "";
        }

        return "PING: " + Math.max(0, currentPing) + " ms";
    }
}
