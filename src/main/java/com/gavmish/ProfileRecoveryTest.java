package com.gavmish;

public class ProfileRecoveryTest {
    public static void main(String[] args) {

        ProfileManager manager = new ProfileManager();
        ProfileStorage storage = new ProfileStorage();

        storage.load(manager);

        System.out.println("\n=== RECOVERED PROFILES ===");
        manager.showProfiles();

        if (!manager.getProfiles().isEmpty()) {
            manager.selectProfile(0);

            System.out.println("\n=== ACTIVE PROFILE ===");
            manager.getActiveProfile().showProfile();
        }
    }
}
