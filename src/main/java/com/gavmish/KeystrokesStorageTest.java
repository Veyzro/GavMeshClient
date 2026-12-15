package com.gavmish;

public class KeystrokesStorageTest {

    public static void main(String[] args) {

        KeystrokesSettings original = new KeystrokesSettings();

        original.setEnabled(true);
        original.setShowWASD(true);
        original.setShowSpace(false);
        original.setShowShift(true);
        original.setShowCtrl(false);
        original.setNormalColor("#FFFFFF");
        original.setPressedColor("#00FF00");
        original.setKeySize(32);
        original.setKeySpacing(5);
        original.setOpacity(85);

        KeystrokesStorage storage = new KeystrokesStorage();

        System.out.println("=== SAVING SETTINGS ===");

        if (!storage.save(original)) {
            System.out.println("TEST FAILED!");
            return;
        }

        KeystrokesSettings recovered = new KeystrokesSettings();

        System.out.println("\n=== LOADING SETTINGS ===");

        if (!storage.load(recovered)) {
            System.out.println("TEST FAILED!");
            return;
        }

        recovered.showSettings();

        boolean passed =
            recovered.isEnabled() &&
            recovered.isShowWASD() &&
            !recovered.isShowSpace() &&
            recovered.isShowShift() &&
            !recovered.isShowCtrl() &&
            "#FFFFFF".equals(recovered.getNormalColor()) &&
            "#00FF00".equals(recovered.getPressedColor()) &&
            recovered.getKeySize() == 32 &&
            recovered.getKeySpacing() == 5 &&
            recovered.getOpacity() == 85;

        System.out.println(
            passed ? "\nKEYSTROKES STORAGE TEST PASSED!"
                   : "\nKEYSTROKES STORAGE TEST FAILED!"
        );
    }
}
