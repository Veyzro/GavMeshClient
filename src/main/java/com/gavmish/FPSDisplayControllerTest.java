package com.gavmish;

public class FPSDisplayControllerTest {

    public static void main(String[] args) {

        FPSDisplayController controller =
                new FPSDisplayController();

        FPSSettings settings = new FPSSettings();

        boolean enabledTest =
                "FPS: 144".equals(
                        controller.buildDisplay(settings, 144));

        settings.setEnabled(false);

        boolean disabledTest =
                "".equals(controller.buildDisplay(settings, 144));

        settings.setEnabled(true);

        boolean negativeTest =
                "FPS: 0".equals(
                        controller.buildDisplay(settings, -10));

        boolean nullTest =
                "".equals(controller.buildDisplay(null, 144));

        boolean passed =
                enabledTest && disabledTest &&
                negativeTest && nullTest;

        System.out.println(
                passed
                ? "FPS DISPLAY CONTROLLER TEST PASSED!"
                : "FPS DISPLAY CONTROLLER TEST FAILED!"
        );
    }
}
