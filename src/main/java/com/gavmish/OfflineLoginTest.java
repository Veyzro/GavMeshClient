package com.gavmish;

public class OfflineLoginTest {
    public static void main(String[] args) {

        OfflineLogin login = new OfflineLogin();

        PlayerProfile profile = login.login("Veyzro");

        if (profile != null) {
            profile.showProfile();
        }
    }
}
