package com.gavmish;

import java.nio.charset.StandardCharsets;
import java.util.UUID;

public class OfflineLogin {

    public PlayerProfile login(String username) {
        if (username == null || !username.matches("[A-Za-z0-9_]{3,16}")) {
            System.out.println("Invalid username!");
            return null;
        }

        UUID uuid = UUID.nameUUIDFromBytes(
            ("OfflinePlayer:" + username).getBytes(StandardCharsets.UTF_8)
        );

        System.out.println("Offline login successful!");

        return new PlayerProfile(username, "Offline", uuid.toString());
    }
}
