package com.gavmish;

public class FullbrightController {

    private boolean enabled;

    public void setEnabled(boolean value) {
        enabled = value;
    }

    public void toggle() {
        enabled = !enabled;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void loadFromProfile(ModProfile profile) {
        if (profile != null) {
            enabled = profile.fullbright;
        }
    }

    public void saveToProfile(ModProfile profile) {
        if (profile != null) {
            profile.fullbright = enabled;
        }
    }
}
