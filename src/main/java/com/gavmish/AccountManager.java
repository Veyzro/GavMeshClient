package com.gavmish;

import java.util.List;

public class AccountManager {

    private final ProfileManager profileManager;
    private final ProfileStorage profileStorage;
    private final OfflineLogin offlineLogin;

    public AccountManager() {
        profileManager = new ProfileManager();
        profileStorage = new ProfileStorage();
        offlineLogin = new OfflineLogin();

        profileStorage.load(profileManager);
    }

    public void addOfflineAccount(String username) {

        if (username == null || !username.matches("[A-Za-z0-9_]{3,16}")) {
            System.out.println("Invalid username!");
            return;
        }

        for (PlayerProfile profile : profileManager.getProfiles()) {
            if (profile.username.equalsIgnoreCase(username)) {
                System.out.println("Account already exists!");
                return;
            }
        }

        PlayerProfile profile = offlineLogin.login(username);

        if (profile != null) {
            profileManager.addProfile(profile);
            saveAccounts();
        }
    }

    public void selectAccount(int index) {
        profileManager.selectProfile(index);
    }

    public void showAccounts() {
        profileManager.showProfiles();
    }

    public PlayerProfile getActiveAccount() {
        return profileManager.getActiveProfile();
    }

    public List<PlayerProfile> getAccounts() {
        return profileManager.getProfiles();
    }

    public void saveAccounts() {
        profileStorage.save(profileManager.getProfiles());
    }
}
