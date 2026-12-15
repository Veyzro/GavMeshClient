package com.gavmish;

import java.util.Scanner;

public class HelloVeyzro {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ClientSettings settings = new ClientSettings();
        SettingsManager manager = new SettingsManager();

        manager.load(settings);

        while (true) {
            System.out.println("\n=== GAV MISH CLIENT ===");
            System.out.println("1. Show FPS: " + settings.showFPS);
            System.out.println("2. Show Ping: " + settings.showPing);
            System.out.println("3. Motion Blur: " + settings.motionBlur);
            System.out.println("4. Hurt Camera: " + settings.hurtCamera);
            System.out.println("5. Save and Exit");

            System.out.print("Choose: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    settings.showFPS = !settings.showFPS;
                    break;
                case 2:
                    settings.showPing = !settings.showPing;
                    break;
                case 3:
                    settings.motionBlur = !settings.motionBlur;
                    break;
                case 4:
                    settings.hurtCamera = !settings.hurtCamera;
                    break;
                case 5:
                    manager.save(settings);
                    System.out.println("GAV MISH CLIENT CLOSED!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
