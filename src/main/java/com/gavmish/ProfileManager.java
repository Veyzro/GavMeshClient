package com.gavmish;

import java.util.ArrayList;
import java.util.List;

public class ProfileManager {

    private final List<PlayerProfile> profiles = new ArrayList<>();
    private PlayerProfile activeProfile;

    public void addProfile(PlayerProfile profile) {
        profiles.add(profile);
        System.out.println("Profile added: " + profile.username);
    }

    public void selectProfile(int index) {
        if (index >= 0 && index < profiles.size()) {
            activeProfile = profiles.get(index);
            System.out.println("Active profile: " + activeProfile.username);
        }
    }

    public PlayerProfile getActiveProfile() {
        return activeProfile;
    }

    public List<PlayerProfile> getProfiles() {
        return profiles;
    }

    public void showProfiles() {
        for (int i = 0; i < profiles.size(); i++) {
            System.out.println(i + ". " + profiles.get(i).username);
        }
    }
}
