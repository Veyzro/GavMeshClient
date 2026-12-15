package com.gavmish;

public class OfflineProfileIntegrationTest {
    public static void main(String[] args) {

        OfflineLogin login = new OfflineLogin();
        ProfileManager manager = new ProfileManager();
        ProfileStorage storage = new ProfileStorage();

        PlayerProfile profile = login.login("Veyzro");

        if (profile == null) {
            return;
        }

        manager.addProfile(profile);
        storage.save(manager.getProfiles());

        System.out.println("\n=== PROFILE SAVED ===");
        manager.showProfiles();
    }
}
