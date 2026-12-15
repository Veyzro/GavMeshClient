package com.gavmish;

public class ProfileStorageTest {
    public static void main(String[] args) {

        ProfileManager manager = new ProfileManager();
        ProfileStorage storage = new ProfileStorage();

        PlayerProfile p1 = new PlayerProfile(
            "Veyzro", "Offline", "VEYZRO-001"
        );

        PlayerProfile p2 = new PlayerProfile(
            "Player2", "Offline", "PLAYER-002"
        );

        manager.addProfile(p1);
        manager.addProfile(p2);

        storage.save(manager.getProfiles());

        ProfileManager loadedManager = new ProfileManager();
        storage.load(loadedManager);

        System.out.println("\n=== SAVED PROFILES ===");
        loadedManager.showProfiles();
    }
}
