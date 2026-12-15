package com.gavmish;

public class ModProfileKeystrokesTest {

    public static void main(String[] args) {

        ModProfileManager manager = new ModProfileManager();

        ModProfile bedwars = new ModProfile("BedWars");
        bedwars.keystrokesSettings.setNormalColor("#00FF00");
        bedwars.keystrokesSettings.setKeySize(32);

        ModProfile skywars = new ModProfile("SkyWars");
        skywars.keystrokesSettings.setNormalColor("#0000FF");
        skywars.keystrokesSettings.setKeySize(24);

        manager.addProfile(bedwars);
        manager.addProfile(skywars);

        ModProfileStorage storage = new ModProfileStorage();
        storage.save(manager.getProfiles());

        ModProfileManager recovered = new ModProfileManager();
        storage.load(recovered);

        boolean passed =
            recovered.getProfiles().size() == 2 &&
            "#00FF00".equals(
                recovered.getProfiles().get(0)
                    .keystrokesSettings.getNormalColor()) &&
            recovered.getProfiles().get(0)
                    .keystrokesSettings.getKeySize() == 32 &&
            "#0000FF".equals(
                recovered.getProfiles().get(1)
                    .keystrokesSettings.getNormalColor()) &&
            recovered.getProfiles().get(1)
                    .keystrokesSettings.getKeySize() == 24;

        System.out.println(
            passed ? "PROFILE KEYSTROKES TEST PASSED!"
                   : "PROFILE KEYSTROKES TEST FAILED!"
        );
    }
}
