package com.gavmish;

public class ClientCoreFullbrightTest {

    public static void main(String[] args) {

        ClientCore core = ClientCore.getInstance();

        ModProfile profile = new ModProfile("FullbrightTest");
        profile.fullbright = true;

        ModProfileManager manager = core.getModProfileManager();

        manager.addProfile(profile);

        int lastIndex = manager.getProfiles().size() - 1;
        manager.selectProfile(lastIndex);

        core.syncFullbrightWithActiveProfile();

        boolean loaded =
                core.getFullbrightController().isEnabled();

        core.getFullbrightController().setEnabled(false);
        core.saveFullbrightToActiveProfile();

        boolean saved = !profile.fullbright;

        if (loaded && saved) {
            System.out.println("CLIENT CORE FULLBRIGHT TEST PASSED!");
        } else {
            System.out.println("CLIENT CORE FULLBRIGHT TEST FAILED!");
            System.out.println("Loaded: " + loaded);
            System.out.println("Saved: " + saved);
        }
    }
}
