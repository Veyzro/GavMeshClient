package com.gavmish;

public class ProfileManagerTest {
    public static void main(String[] args) {

        ProfileManager manager = new ProfileManager();

        PlayerProfile p1 = new PlayerProfile(
            "Veyzro", "Offline", "VEYZRO-001"
        );

        PlayerProfile p2 = new PlayerProfile(
            "Player2", "Offline", "PLAYER-002"
        );

        manager.addProfile(p1);
        manager.addProfile(p2);

        System.out.println("\n=== PROFILES ===");
        manager.showProfiles();

        System.out.println("\n=== SELECT PROFILE ===");
        manager.selectProfile(0);

        System.out.println("\n=== ACTIVE PROFILE ===");
        manager.getActiveProfile().showProfile();
    }
}
