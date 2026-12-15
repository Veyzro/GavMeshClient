package com.gavmish;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.Comparator;

public class CrosshairFileManager {

    private final File directory;

    public CrosshairFileManager(File directory) {
        if (directory == null) {
            throw new IllegalArgumentException("Directory cannot be null!");
        }

        this.directory = directory;
    }

    private boolean isValidName(String name) {
        return name != null &&
               name.matches("[A-Za-z0-9_-]+\\.gmcross");
    }

    public File[] listFiles() {
        if (!directory.exists() && !directory.mkdirs()) {
            System.out.println("Could not create directory!");
            return new File[0];
        }

        File[] files = directory.listFiles(
            (dir, name) -> isValidName(name)
        );

        if (files == null) {
            return new File[0];
        }

        Arrays.sort(files, Comparator.comparing(File::getName));
        return files;
    }

    public void showFiles() {
        System.out.println("=== GAV MISH CROSSHAIR FILES ===");

        File[] files = listFiles();

        if (files.length == 0) {
            System.out.println("No crosshair files found.");
            return;
        }

        for (File file : files) {
            System.out.println("- " + file.getName());
        }
    }

    public File findFile(String name) {
        if (!isValidName(name)) {
            return null;
        }

        File file = new File(directory, name);

        return file.isFile() ? file : null;
    }

    public boolean renameFile(String oldName, String newName) {
        if (!isValidName(oldName) || !isValidName(newName)) {
            return false;
        }

        File oldFile = findFile(oldName);
        File newFile = new File(directory, newName);

        if (oldFile == null || newFile.exists()) {
            return false;
        }

        try {
            Files.move(oldFile.toPath(), newFile.toPath());
            return true;
        } catch (IOException e) {
            System.out.println("Rename failed!");
            return false;
        }
    }

    public boolean deleteFile(String name) {
        File file = findFile(name);

        if (file == null) {
            return false;
        }

        try {
            return Files.deleteIfExists(file.toPath());
        } catch (IOException e) {
            System.out.println("Delete failed!");
            return false;
        }
    }
}
