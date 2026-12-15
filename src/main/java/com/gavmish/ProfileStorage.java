package com.gavmish;

import java.io.*;
import java.util.List;

public class ProfileStorage {

    private final String fileName = "gavmish_profiles.txt";

    public void save(List<PlayerProfile> profiles) {

        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {

            for (PlayerProfile profile : profiles) {
                writer.println(profile.username + "|" +
                    profile.accountType + "|" +
                    profile.uuid + "|" +
                    profile.selectedSkin + "|" +
                    profile.selectedCape);
            }

            System.out.println("Profiles saved!");

        } catch (Exception e) {
            System.out.println("Could not save profiles!");
        }
    }

    public void load(ProfileManager manager) {

        File file = new File(fileName);

        if (!file.exists()) {
            System.out.println("No saved profiles found.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split("\\|", -1);

                if (data.length == 5) {
                    PlayerProfile profile = new PlayerProfile(
                        data[0], data[1], data[2]
                    );

                    profile.selectedSkin = data[3];
                    profile.selectedCape = data[4];

                    manager.addProfile(profile);
                }
            }

            System.out.println("Profiles loaded!");

        } catch (Exception e) {
            System.out.println("Could not load profiles!");
        }
    }
}
