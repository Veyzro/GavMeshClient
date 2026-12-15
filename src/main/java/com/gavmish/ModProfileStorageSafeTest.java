package com.gavmish;

import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class ModProfileStorageSafeTest {

    public static void main(String[] args) throws Exception {

        File tempDir = Files.createTempDirectory("gavmish-test").toFile();
        File testFile = new File(tempDir, "test_profiles.txt");

        ModProfile profile = new ModProfile("IsolatedTest");

        profile.keystrokesSettings.setNormalColor("#00FF00");
        profile.cpsSettings.setTextColor("#0000FF");

        List<ModProfile> profiles = new ArrayList<>();
        profiles.add(profile);

        ModProfileStorage storage = new ModProfileStorage(testFile);
        storage.save(profiles);

        ModProfileManager recovered = new ModProfileManager();
        storage.load(recovered);

        boolean passed =
            recovered.getProfiles().size() == 1 &&
            "#00FF00".equals(
                recovered.getProfiles().get(0)
                    .keystrokesSettings.getNormalColor()
            ) &&
            "#0000FF".equals(
                recovered.getProfiles().get(0)
                    .cpsSettings.getTextColor()
            );

        System.out.println(
            passed
                ? "SAFE STORAGE TEST PASSED!"
                : "SAFE STORAGE TEST FAILED!"
        );

        Files.deleteIfExists(testFile.toPath());
        Files.deleteIfExists(tempDir.toPath());
    }
}
