package com.gavmish;

public class PlayerProfile {

    public String username;
    public String accountType;
    public String uuid;
    public String selectedSkin;
    public String selectedCape;

    public PlayerProfile(String username, String accountType, String uuid) {
        this.username = username;
        this.accountType = accountType;
        this.uuid = uuid;
        this.selectedSkin = "Default";
        this.selectedCape = "None";
    }

    public void showProfile() {
        System.out.println("=== PLAYER PROFILE ===");
        System.out.println("Username: " + username);
        System.out.println("Account Type: " + accountType);
        System.out.println("UUID: " + uuid);
        System.out.println("Skin: " + selectedSkin);
        System.out.println("Cape: " + selectedCape);
    }
}
