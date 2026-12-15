package com.gavmish;

import java.util.ArrayList;
import java.util.List;

public class ModProfileSettingsTest {

    public static void main(String[] args) {

        ModProfile profile = new ModProfile("TemporaryTest");

        profile.keystrokesSettings.setNormalColor("#00FF00");
        profile.keystrokesSettings.setKeySize(32);

        profile.cpsSettings.setTextColor("#0000FF");
        profile.cpsSettings.setTextSize(20);
        profile.cpsSettings.setDisplayMode("Left");

        List<ModProfile> profiles = new ArrayList<>();
        profiles.add(profile);

        ModProfileStorage storage = new ModProfileStorage();
        storage.save(profiles);

        ModProfileManager recovered = new ModProfileManager();
        storage.load(recovered);

        if (recovered.getProfiles().size() != 1) {
            System.out.println("TEST FAILED!");
            return;
        }

        ModProfile result = recovered.getProfiles().get(0);

        boolean passed =
            "#00FF00".equals(result.keystrokesSettings.getNormalColor()) &&
            result.keystrokesSettings.getKeySize() == 32 &&
            "#0000FF".equals(result.cpsSettings.getTextColor()) &&
            result.cpsSettings.getTextSize() == 20 &&
            "Left".equals(result.cpsSettings.getDisplayMode());

        System.out.println(
            passed
                ? "MOD PROFILE SETTINGS TEST PASSED!"
                : "MOD PROFILE SETTINGS TEST FAILED!"
        );
    }
}
