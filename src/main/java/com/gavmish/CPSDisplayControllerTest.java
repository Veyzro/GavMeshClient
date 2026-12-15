package com.gavmish;

public class CPSDisplayControllerTest {

    public static void main(String[] args) {

        CPSSettings settings = new CPSSettings();
        CPSEngine engine = new CPSEngine();
        CPSDisplayController controller =
                new CPSDisplayController();

        engine.registerLeftClick();
        engine.registerLeftClick();
        engine.registerRightClick();

        String both = controller.buildDisplay(settings, engine);

        settings.setDisplayMode("Left");
        String left = controller.buildDisplay(settings, engine);

        settings.setDisplayMode("Right");
        String right = controller.buildDisplay(settings, engine);

        settings.setEnabled(false);
        String disabled = controller.buildDisplay(settings, engine);

        boolean passed =
                both.contains("L: 2") &&
                both.contains("R: 1") &&
                left.equals("L: 2") &&
                right.equals("R: 1") &&
                disabled.isEmpty();

        System.out.println("Display Test: " + passed);
        System.out.println(
                passed
                ? "CPS DISPLAY TEST PASSED!"
                : "CPS DISPLAY TEST FAILED!"
        );
    }
}
