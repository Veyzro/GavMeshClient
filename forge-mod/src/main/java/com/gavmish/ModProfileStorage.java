package com.gavmish;

import java.io.*;
import java.util.List;

public class ModProfileStorage {

    private final File file;

    public ModProfileStorage() {
        this(new File("gavmish_mod_profiles.txt"));
    }

    public ModProfileStorage(File file) {
        if (file == null) {
            throw new IllegalArgumentException("File cannot be null");
        }
        this.file = file;
    }

    public void save(List<ModProfile> profiles) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {

            for (ModProfile p : profiles) {
                KeystrokesSettings k = p.keystrokesSettings;
                CPSSettings c = p.cpsSettings;
                FPSSettings f = p.fpsSettings;
                PingSettings g = p.pingSettings;

                writer.println(
                    p.name + "|" +
                    p.keystrokes + "|" +
                    p.cps + "|" +
                    p.fps + "|" +
                    p.ping + "|" +
                    p.toggleSprint + "|" +
                    p.crosshairColor + "|" +

                    k.isEnabled() + "|" +
                    k.isShowWASD() + "|" +
                    k.isShowSpace() + "|" +
                    k.isShowShift() + "|" +
                    k.isShowCtrl() + "|" +
                    k.getNormalColor() + "|" +
                    k.getPressedColor() + "|" +
                    k.getKeySize() + "|" +
                    k.getKeySpacing() + "|" +
                    k.getOpacity() + "|" +

                    c.isEnabled() + "|" +
                    c.isShowLeftCPS() + "|" +
                    c.isShowRightCPS() + "|" +
                    c.getTextColor() + "|" +
                    c.getBackgroundColor() + "|" +
                    c.getTextSize() + "|" +
                    c.getOpacity() + "|" +
                    c.getDisplayMode() + "|" +

                    f.isEnabled() + "|" +
                    f.getTextColor() + "|" +
                    f.getTextSize() + "|" +
                    f.getOpacity() + "|" +

                    g.isEnabled() + "|" +
                    g.getTextColor() + "|" +
                    g.getTextSize() + "|" +
                    g.getOpacity() + "|" +

                    p.fullbright
                );
            }

            System.out.println("Mod Profiles Saved!");

        } catch (Exception e) {
            System.out.println("Could not save Mod Profiles: " + e.getMessage());
        }
    }

    public void load(ModProfileManager manager) {
        if (!file.exists()) {
            System.out.println("No saved Mod Profiles found.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] d = line.split("\\|", -1);

                if (d.length != 7 &&
                    d.length != 17 &&
                    d.length != 25 &&
                    d.length != 29 &&
                    d.length != 33 &&
                    d.length != 34) {
                    continue;
                }

                ModProfile p = new ModProfile(d[0]);

                p.keystrokes = Boolean.parseBoolean(d[1]);
                p.cps = Boolean.parseBoolean(d[2]);
                p.fps = Boolean.parseBoolean(d[3]);
                p.ping = Boolean.parseBoolean(d[4]);
                p.toggleSprint = Boolean.parseBoolean(d[5]);
                p.crosshairColor = d[6];

                if (d.length >= 17) {
                    KeystrokesSettings k = p.keystrokesSettings;
                    k.setEnabled(Boolean.parseBoolean(d[7]));
                    k.setShowWASD(Boolean.parseBoolean(d[8]));
                    k.setShowSpace(Boolean.parseBoolean(d[9]));
                    k.setShowShift(Boolean.parseBoolean(d[10]));
                    k.setShowCtrl(Boolean.parseBoolean(d[11]));
                    k.setNormalColor(d[12]);
                    k.setPressedColor(d[13]);
                    k.setKeySize(Integer.parseInt(d[14]));
                    k.setKeySpacing(Integer.parseInt(d[15]));
                    k.setOpacity(Integer.parseInt(d[16]));
                }

                if (d.length >= 25) {
                    CPSSettings c = p.cpsSettings;
                    c.setEnabled(Boolean.parseBoolean(d[17]));
                    c.setShowLeftCPS(Boolean.parseBoolean(d[18]));
                    c.setShowRightCPS(Boolean.parseBoolean(d[19]));
                    c.setTextColor(d[20]);
                    c.setBackgroundColor(d[21]);
                    c.setTextSize(Integer.parseInt(d[22]));
                    c.setOpacity(Integer.parseInt(d[23]));
                    c.setDisplayMode(d[24]);
                }

                if (d.length >= 29) {
                    FPSSettings f = p.fpsSettings;
                    f.setEnabled(Boolean.parseBoolean(d[25]));
                    f.setTextColor(d[26]);
                    f.setTextSize(Integer.parseInt(d[27]));
                    f.setOpacity(Integer.parseInt(d[28]));
                }

                if (d.length >= 33) {
                    PingSettings g = p.pingSettings;
                    g.setEnabled(Boolean.parseBoolean(d[29]));
                    g.setTextColor(d[30]);
                    g.setTextSize(Integer.parseInt(d[31]));
                    g.setOpacity(Integer.parseInt(d[32]));
                }

                if (d.length == 34) {
                    p.fullbright = Boolean.parseBoolean(d[33]);
                }

                manager.addProfile(p);
            }

            System.out.println("Mod Profiles Loaded!");

        } catch (Exception e) {
            System.out.println("Could not load Mod Profiles: " + e.getMessage());
        }
    }
}
