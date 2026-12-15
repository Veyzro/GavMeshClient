package com.gavmish;

public class CPSStorageTest {

    public static void main(String[] args) {

        CPSSettings original = new CPSSettings();

        original.setEnabled(true);
        original.setShowLeftCPS(true);
        original.setShowRightCPS(false);
        original.setTextColor("#00FF00");
        original.setBackgroundColor("#222222");
        original.setTextSize(20);
        original.setOpacity(75);
        original.setDisplayMode("Left");

        CPSStorage storage = new CPSStorage();

        System.out.println("=== SAVING CPS ===");

        if (!storage.save(original)) {
            System.out.println("TEST FAILED!");
            return;
        }

        CPSSettings recovered = new CPSSettings();

        System.out.println("\n=== LOADING CPS ===");

        if (!storage.load(recovered)) {
            System.out.println("TEST FAILED!");
            return;
        }

        recovered.showSettings();

        boolean passed =
            recovered.isEnabled() &&
            recovered.isShowLeftCPS() &&
            !recovered.isShowRightCPS() &&
            "#00FF00".equals(recovered.getTextColor()) &&
            "#222222".equals(recovered.getBackgroundColor()) &&
            recovered.getTextSize() == 20 &&
            recovered.getOpacity() == 75 &&
            "Left".equals(recovered.getDisplayMode());

        System.out.println(
            passed
                ? "\nCPS STORAGE TEST PASSED!"
                : "\nCPS STORAGE TEST FAILED!"
        );
    }
}
