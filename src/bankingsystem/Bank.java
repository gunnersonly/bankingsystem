/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bankingsystem;

// The bank stores all accounts and all online users.
// relation: a Bank HAS many Accounts and many OnlineUsers (arrays)
public class Bank {

    private Account[] accounts = new Account[100];
    private int accountCount = 0;

    private OnlineUser[] users = new OnlineUser[100];
    private int userCount = 0;

    private Account[] donationAccounts = new Account[4];

    private int nextAccountNumber = 231921;

    // Runs once when the bank is created: makes the 4 donation accounts
    public Bank() {
        String[] names = {"MEKEDONIYA", "MUDAY", "GERGESON", "OTHER CHARITIES FUND"};
        for (int i = 0; i < 4; i++) {
            Customer charity = new Customer(names[i], "-");
            Account acc = new Account(900001 + i, charity, 0);
            accounts[accountCount] = acc;
            accountCount++;
            donationAccounts[i] = acc;
        }
    }

    // Create a new account and save it. Returns null if the bank is full.
    public Account createAccount(Customer customer, double firstDeposit) {
        if (accountCount >= 100) {
            return null;
        }
        Account acc = new Account(nextAccountNumber, customer, firstDeposit);
        nextAccountNumber++;
        accounts[accountCount] = acc;
        accountCount++;
        return acc;
    }

    // Find an account by its number. Returns null if not found.
    public Account findAccount(int accountNumber) {
        for (int i = 0; i < accountCount; i++) {
            if (accounts[i].getAccountNumber() == accountNumber) {
                return accounts[i];
            }
        }
        return null;
    }

    // Donation option 1..4 -> the matching donation account (null if invalid)
    public Account getDonationAccount(int option) {
        if (option >= 1 && option <= 4) {
            return donationAccounts[option - 1];
        }
        return null;
    }

    // Register for online banking. Returns false if it is not possible.
    public boolean register(int accountNumber, String username, int pin) {
        Account acc = findAccount(accountNumber);
        if (acc == null) {
            return false;               // account does not exist
        }
        if (pin < 1000 || pin > 9999) {
            return false;               // PIN must be 4 digits
        }
        if (userCount >= 100) {
            return false;               // no more space
        }
        for (int i = 0; i < userCount; i++) {
            if (users[i].getUsername().equals(username)) {
                return false;           // username already used
            }
            if (users[i].getAccount() == acc) {
                return false;           // account already registered
            }
        }
        users[userCount] = new OnlineUser(username, pin, acc);
        userCount++;
        return true;
    }

    // Log in. Returns the user if username and PIN are right, otherwise null.
    public OnlineUser login(String username, int pin) {
        for (int i = 0; i < userCount; i++) {
            if (users[i].getUsername().equals(username) && users[i].checkPin(pin)) {
                return users[i];
            }
        }
        return null;
    }
}