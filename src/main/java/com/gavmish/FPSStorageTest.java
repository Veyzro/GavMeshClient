package com.gavmish;

import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class FPSStorageTest {

    public static void main(String[] args) throws Exception {

        File dir = Files.createTempDirectory("fps-test").toFile();
        File file = new File(dir, "profiles.txt");

        ModProfile profile = new ModProfile("FPSTest");

        profile.fpsSettings.setEnabled(true);
        profile.fpsSettings.setTextColor("#00FF00");
        profile.fpsSettings.setTextSize(24);
        profile.fpsSettings.setOpacity(75);

        List<ModProfile> profiles = new ArrayList<>();
        profiles.add(profile);

        ModProfileStorage storage = new ModProfileStorage(file);
        storage.save(profiles);

        ModProfileManager recovered = new ModProfileManager();
        storage.load(recovered);

        FPSSettings result =
                recovered.getProfiles().get(0).fpsSettings;

        boolean passed =
                result.isEnabled() &&
                "#00FF00".equals(result.getTextColor()) &&
                result.getTextSize() == 24 &&
                result.getOpacity() == 75;

        System.out.println(
                passed
                ? "FPS STORAGE TEST PASSED!"
                : "FPS STORAGE TEST FAILED!"
        );

        Files.deleteIfExists(file.toPath());
        Files.deleteIfExists(dir.toPath());
    }
}
