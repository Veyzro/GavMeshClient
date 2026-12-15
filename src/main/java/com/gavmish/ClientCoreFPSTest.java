package com.gavmish;

public class ClientCoreFPSTest {

    public static void main(String[] args) {

        ClientCore core = new ClientCore();

        ModProfile profile = new ModProfile("FPSTest");
        core.getModProfileManager().addProfile(profile);

        int index = core.getModProfileManager()
                .getProfiles().size() - 1;

        core.selectModProfile(index);

        boolean passed =
                core.getActiveFPSSettings() == profile.fpsSettings;

        System.out.println(passed
                ? "CLIENT CORE FPS TEST PASSED!"
                : "CLIENT CORE FPS TEST FAILED!");
    }
}
