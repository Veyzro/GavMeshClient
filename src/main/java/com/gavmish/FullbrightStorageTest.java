package com.gavmish;

import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class FullbrightStorageTest {

    public static void main(String[] args) throws Exception {

        File dir = Files.createTempDirectory("fullbright-test").toFile();
        File file = new File(dir, "profiles.txt");

        ModProfile profile = new ModProfile("FullbrightTest");
        profile.fullbright = true;

        List<ModProfile> profiles = new ArrayList<>();
        profiles.add(profile);

        ModProfileStorage storage = new ModProfileStorage(file);
        storage.save(profiles);

        ModProfileManager recovered = new ModProfileManager();
        storage.load(recovered);

        boolean passed =
                recovered.getProfiles().size() == 1 &&
                recovered.getProfiles().get(0).fullbright;

        System.out.println(passed
                ? "FULLBRIGHT STORAGE TEST PASSED!"
                : "FULLBRIGHT STORAGE TEST FAILED!");

        Files.deleteIfExists(file.toPath());
        Files.deleteIfExists(dir.toPath());
    }
}
