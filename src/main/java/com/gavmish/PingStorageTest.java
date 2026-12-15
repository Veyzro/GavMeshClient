package com.gavmish;

import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class PingStorageTest {

    public static void main(String[] args) throws Exception {

        File dir = Files.createTempDirectory("ping-test").toFile();
        File file = new File(dir, "profiles.txt");

        ModProfile profile = new ModProfile("PingTest");

        profile.pingSettings.setEnabled(true);
        profile.pingSettings.setTextColor("#00FF00");
        profile.pingSettings.setTextSize(22);
        profile.pingSettings.setOpacity(80);

        List<ModProfile> profiles = new ArrayList<>();
        profiles.add(profile);

        ModProfileStorage storage = new ModProfileStorage(file);
        storage.save(profiles);

        ModProfileManager recovered = new ModProfileManager();
        storage.load(recovered);

        boolean passed = false;

        if (!recovered.getProfiles().isEmpty()) {
            PingSettings result =
                    recovered.getProfiles().get(0).pingSettings;

            passed =
                    result.isEnabled()
                    && "#00FF00".equals(result.getTextColor())
                    && result.getTextSize() == 22
                    && result.getOpacity() == 80;
        }

        System.out.println(passed
                ? "PING STORAGE TEST PASSED!"
                : "PING STORAGE TEST FAILED!");

        Files.deleteIfExists(file.toPath());
        Files.deleteIfExists(dir.toPath());
    }
}
