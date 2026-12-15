package com.gavmish;

import java.io.File;
import java.nio.file.Files;

public class CrosshairFileManagerTest {

    public static void main(String[] args) throws Exception {

        File directory = Files.createTempDirectory("gavmish-test").toFile();

        CrosshairFileManager manager =
                new CrosshairFileManager(directory);

        File sample = new File(directory, "Test.gmcross");
        Files.write(sample.toPath(), "TEST".getBytes());

        System.out.println("=== FILE MANAGER TEST ===");

        System.out.println("Find Test: " +
                (manager.findFile("Test.gmcross") != null));

        System.out.println("Invalid Name Rejected: " +
                (manager.findFile("../test.gmcross") == null));

        manager.showFiles();

        boolean renamed =
                manager.renameFile("Test.gmcross", "NewTest.gmcross");

        System.out.println("Rename Test: " + renamed);

        boolean found =
                manager.findFile("NewTest.gmcross") != null;

        System.out.println("New File Found: " + found);

        boolean deleted =
                manager.deleteFile("NewTest.gmcross");

        System.out.println("Delete Test: " + deleted);

        boolean passed = renamed && found && deleted;

        System.out.println(
                passed ? "FILE MANAGER TEST PASSED!"
                       : "FILE MANAGER TEST FAILED!"
        );

        Files.deleteIfExists(directory.toPath());
    }
}
