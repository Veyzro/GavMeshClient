package com.gavmish;

public class AccountManagerTest {
    public static void main(String[] args) {

        AccountManager accounts = new AccountManager();

        accounts.addOfflineAccount("Veyzro2");
        accounts.addOfflineAccount("Player123");

        System.out.println("\n=== ALL ACCOUNTS ===");
        accounts.showAccounts();

        System.out.println("\n=== SELECT ACCOUNT ===");
        accounts.selectAccount(0);

        System.out.println("\n=== ACTIVE ACCOUNT ===");
        accounts.getActiveAccount().showProfile();
    }
}
