package com.gavmish;

public class ClientCore {

    private static ClientCore instance;

    private final AccountManager accountManager;
    private final ClientSettings clientSettings;
    private final SettingsManager settingsManager;
    private final ModProfileManager modProfileManager;
    private final ModProfileStorage modProfileStorage;
    private final FullbrightController fullbrightController = new FullbrightController();


    private boolean initialized;

    public ClientCore() {
        accountManager = new AccountManager();

        clientSettings = new ClientSettings();
        settingsManager = new SettingsManager();

        modProfileManager = new ModProfileManager();
        modProfileStorage = new ModProfileStorage();

        settingsManager.load(clientSettings);
        modProfileStorage.load(modProfileManager);
    }

    public void initialize() {
        if (initialized) {
            return;
        }

        initialized = true;
        System.out.println("GAV MISH CLIENT CORE INITIALIZED!");
    }

    public static ClientCore getInstance() {
        if (instance == null) {
            instance = new ClientCore();
        }

        return instance;
    }

    public AccountManager getAccountManager() {
        return accountManager;
    }

    public ClientSettings getClientSettings() {
        return clientSettings;
    }

    public ModProfileManager getModProfileManager() {
        return modProfileManager;
    }

    public ModProfile getActiveModProfile() {
        return modProfileManager.getActiveProfile();
    }

    public KeystrokesSettings getActiveKeystrokesSettings() {
        return modProfileManager.getActiveKeystrokesSettings();
    }

    public CPSSettings getActiveCPSSettings() {
        ModProfile profile = modProfileManager.getActiveProfile();

        if (profile == null) {
            return null;
        }

        return profile.cpsSettings;
    }

    public FPSSettings getActiveFPSSettings() {
        ModProfile profile = modProfileManager.getActiveProfile();
        if (profile == null) return null;
        return profile.fpsSettings;
    }

    public PingSettings getActivePingSettings() {
        ModProfile profile = modProfileManager.getActiveProfile();
        if (profile == null) return null;
        return profile.pingSettings;
    }

    public FullbrightController getFullbrightController() {
        return fullbrightController;
    }

    public void syncFullbrightWithActiveProfile() {
        fullbrightController.loadFromProfile(modProfileManager.getActiveProfile());
    }

    public void saveFullbrightToActiveProfile() {
        fullbrightController.saveToProfile(modProfileManager.getActiveProfile());
    }

    public void selectModProfile(int index) {
        modProfileManager.selectProfile(index);
    }

    public void saveAll() {
        settingsManager.save(clientSettings);
        accountManager.saveAccounts();
        modProfileStorage.save(modProfileManager.getProfiles());
    }

    public boolean isInitialized() {
        return initialized;
    }
}
