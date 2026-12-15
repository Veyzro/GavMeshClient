package com.gavmish;

public class FullbrightControllerTest {

    public static void main(String[] args) {

        FullbrightController controller =
                new FullbrightController();

        boolean initiallyOff = !controller.isEnabled();

        controller.toggle();
        boolean turnedOn = controller.isEnabled();

        controller.toggle();
        boolean turnedOff = !controller.isEnabled();

        ModProfile profile = new ModProfile("Test");
        profile.fullbright = true;

        controller.loadFromProfile(profile);
        boolean loaded = controller.isEnabled();

        controller.setEnabled(false);
        controller.saveToProfile(profile);
        boolean saved = !profile.fullbright;

        boolean passed = initiallyOff && turnedOn &&
                turnedOff && loaded && saved;

        System.out.println(passed
                ? "FULLBRIGHT CONTROLLER TEST PASSED!"
                : "FULLBRIGHT CONTROLLER TEST FAILED!");
    }
}
