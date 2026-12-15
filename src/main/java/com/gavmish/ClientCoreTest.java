package com.gavmish;

public class ClientCoreTest {
    public static void main(String[] args) {

        ClientCore core = ClientCore.getInstance();

        core.initialize();

        System.out.println("\n=== CORE STATUS ===");
        System.out.println("Initialized: " + core.isInitialized());

        System.out.println("\n=== ACCOUNT MANAGER ===");
        core.getAccountManager().showAccounts();

        System.out.println("\n=== CLIENT SETTINGS ===");
        System.out.println("Show FPS: " +
            core.getClientSettings().showFPS);

        System.out.println("Show Ping: " +
            core.getClientSettings().showPing);

        System.out.println("\nGAV MISH CLIENT TEST COMPLETE!");
    }
}
