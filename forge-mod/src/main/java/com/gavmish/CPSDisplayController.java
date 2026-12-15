package com.gavmish;

public class CPSDisplayController {

    public String buildDisplay(
            CPSSettings settings,
            CPSEngine engine) {

        if (settings == null || engine == null ||
                !settings.isEnabled()) {
            return "";
        }

        String mode = settings.getDisplayMode();

        boolean showLeft =
                settings.isShowLeftCPS() &&
                !"Right".equals(mode);

        boolean showRight =
                settings.isShowRightCPS() &&
                !"Left".equals(mode);

        StringBuilder display = new StringBuilder();

        if (showLeft) {
            display.append("L: ").append(engine.getLeftCPS());
        }

        if (showRight) {
            if (display.length() > 0) {
                display.append(" | ");
            }

            display.append("R: ").append(engine.getRightCPS());
        }

        return display.toString();
    }
}
