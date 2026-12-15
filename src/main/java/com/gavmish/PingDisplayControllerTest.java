package com.gavmish;

public class PingDisplayControllerTest {

    public static void main(String[] args) {

        PingDisplayController controller =
                new PingDisplayController();

        PingSettings settings = new PingSettings();

        boolean enabled =
                "PING: 45 ms".equals(
                        controller.buildDisplay(settings, 45));

        settings.setEnabled(false);

        boolean disabled =
                "".equals(controller.buildDisplay(settings, 45));

        boolean negative =
                "PING: 0 ms".equals(
                        controller.buildDisplay(new PingSettings(), -5));

        boolean nullTest =
                "".equals(controller.buildDisplay(null, 45));

        System.out.println("Enabled: " + enabled);
        System.out.println("Disabled: " + disabled);
        System.out.println("Negative: " + negative);
        System.out.println("Null: " + nullTest);

        boolean passed =
                enabled && disabled && negative && nullTest;

        System.out.println(passed
                ? "PING DISPLAY TEST PASSED!"
                : "PING DISPLAY TEST FAILED!");
    }
}
