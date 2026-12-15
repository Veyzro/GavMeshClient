package com.gavmish;

public class ClientCoreKeystrokesTest {

    public static void main(String[] args) {

        ClientCore core = new ClientCore();

        ModProfileManager manager = core.getModProfileManager();

        ModProfile bedwars = new ModProfile("BedWars");
        bedwars.keystrokesSettings.setNormalColor("#00FF00");
        bedwars.keystrokesSettings.setKeySize(32);

        ModProfile skywars = new ModProfile("SkyWars");
        skywars.keystrokesSettings.setNormalColor("#0000FF");
        skywars.keystrokesSettings.setKeySize(24);

        manager.addProfile(bedwars);
        manager.addProfile(skywars);

        core.selectModProfile(0);

        KeystrokesSettings first = core.getActiveKeystrokesSettings();

        boolean bedwarsPassed =
                first != null &&
                "#00FF00".equals(first.getNormalColor()) &&
                first.getKeySize() == 32;

        core.selectModProfile(1);

        KeystrokesSettings second = core.getActiveKeystrokesSettings();

        boolean skywarsPassed =
                second != null &&
                "#0000FF".equals(second.getNormalColor()) &&
                second.getKeySize() == 24;

        System.out.println("BedWars: " + bedwarsPassed);
        System.out.println("SkyWars: " + skywarsPassed);

        System.out.println(
            bedwarsPassed && skywarsPassed
                ? "CLIENT CORE KEYSTROKES TEST PASSED!"
                : "CLIENT CORE KEYSTROKES TEST FAILED!"
        );
    }
}
