package com.gavmish;

import java.util.ArrayList;
import java.util.List;

public class ModProfileManager {

    private final List<ModProfile> profiles = new ArrayList<>();
    private ModProfile activeProfile;

    public void addProfile(ModProfile profile) {
        if (profile == null) {
            return;
        }

        profiles.add(profile);

        if (activeProfile == null) {
            activeProfile = profile;
        }

        System.out.println("Mod Profile Added: " + profile.name);
    }

    public void selectProfile(int index) {
        if (index >= 0 && index < profiles.size()) {
            activeProfile = profiles.get(index);
            System.out.println("Active Mod Profile: " + activeProfile.name);
        } else {
            System.out.println("Invalid profile index!");
        }
    }

    public void showProfiles() {
        for (int i = 0; i < profiles.size(); i++) {
            String active = profiles.get(i) == activeProfile
                    ? " [ACTIVE]" : "";

            System.out.println(i + ". " + profiles.get(i).name + active);
        }
    }

    public ModProfile getActiveProfile() {
        return activeProfile;
    }

    public KeystrokesSettings getActiveKeystrokesSettings() {
        if (activeProfile == null) {
            return null;
        }

        return activeProfile.keystrokesSettings;
    }

    public List<ModProfile> getProfiles() {
        return profiles;
    }
}
