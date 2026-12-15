package com.gavmish;

public class ModProfile {

    public String name;

    public boolean keystrokes = true;
    public boolean cps = true;
    public boolean fps = true;
    public boolean ping = true;
    public boolean fullbright = false;
    public boolean toggleSprint = false;

    public String crosshairColor = "White";

    public KeystrokesSettings keystrokesSettings =
            new KeystrokesSettings();

    public CPSSettings cpsSettings =
            new CPSSettings();

    public FPSSettings fpsSettings =
            new FPSSettings();

    public PingSettings pingSettings =
            new PingSettings();

    public ModProfile(String name) {
        this.name = name;
    }

    public void showProfile() {
        System.out.println("=== " + name + " PROFILE ===");
        System.out.println("Keystrokes: " + keystrokes);
        System.out.println("CPS: " + cps);
        System.out.println("FPS: " + fps);
        System.out.println("Ping: " + ping);
        System.out.println("Fullbright: " + fullbright);
        System.out.println("Toggle Sprint: " + toggleSprint);
        System.out.println("Crosshair: " + crosshairColor);

        System.out.println("--- KEYSTROKES SETTINGS ---");
        keystrokesSettings.showSettings();

        System.out.println("--- CPS SETTINGS ---");
        cpsSettings.showSettings();

        System.out.println("--- FPS SETTINGS ---");
        fpsSettings.showSettings();

        System.out.println("--- PING SETTINGS ---");
        pingSettings.showSettings();
    }
}
