package com.gavmish;

public class CrosshairStorageTest {

    public static void main(String[] args) {

        CrosshairSettings original = new CrosshairSettings();

        original.setShape("Circle");
        original.setColor("#00FF00");
        original.setSize(20);
        original.setThickness(4);
        original.setGap(8);
        original.setOpacity(85);
        original.setOutline(true);
        original.setDynamic(true);

        CrosshairStorage storage = new CrosshairStorage();

        System.out.println("=== SAVING CROSSHAIR ===");
        storage.save(original);

        CrosshairSettings recovered = new CrosshairSettings();

        System.out.println("\n=== LOADING CROSSHAIR ===");
        storage.load(recovered);

        System.out.println("\n=== RECOVERED SETTINGS ===");
        recovered.showSettings();
    }
}
