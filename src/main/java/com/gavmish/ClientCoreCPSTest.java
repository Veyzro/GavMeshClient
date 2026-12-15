package com.gavmish;

public class ClientCoreCPSTest {

    public static void main(String[] args) {

        ClientCore core = new ClientCore();

        ModProfile profile = new ModProfile("CPSTest");

        core.getModProfileManager().addProfile(profile);

        int index = core.getModProfileManager()
                .getProfiles().size() - 1;

        core.selectModProfile(index);

        CPSSettings settings = core.getActiveCPSSettings();

        boolean passed =
                settings != null &&
                settings == profile.cpsSettings;

        System.out.println(
                passed
                ? "CLIENT CORE CPS TEST PASSED!"
                : "CLIENT CORE CPS TEST FAILED!"
        );
    }
}
