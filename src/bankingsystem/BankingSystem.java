/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bankingsystem;

/**
 *
 * @author hacker19
 */


import java.util.Scanner;

public class BankingSystem {

    static Scanner input = new Scanner(System.in);
    static Bank bank = new Bank();

    public static void main(String[] args) {

        // Our first customer, so we can log in right away
        Customer girma = new Customer("Girma moges", "0911000000");
        Account firstAccount = bank.createAccount(girma, 1000);
        bank.register(firstAccount.getAccountNumber(), "girma", 4205);

        System.out.println("-----------------------------------");
        System.out.println("  WELCOME TO OMEGA ONLINE BANKING");
        System.out.println("-----------------------------------");

        int choice;
        do {
            System.out.println("\n  ===============================");
            System.out.println("    1. CREATE ACCOUNT");
            System.out.println("    2. REGISTER FOR ONLINE BANKING");
            System.out.println("    3. LOG IN");
            System.out.println("    0. EXIT");
            System.out.println("  ===============================");
            System.out.print("ENTER AN OPTION: ");
            choice = input.nextInt();
            input.nextLine();   // clears the Enter key left after the number

            switch (choice) {
                case 1:
                    createAccountMenu();
                    break;
                case 2:
                    registerMenu();
                    break;
                case 3:
                    loginMenu();
                    break;
                case 0:
                    System.out.println("THANKS FOR VISITING!");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
                    break;
            }
        } while (choice != 0);

        input.close();
    }

    // 1. CREATE ACCOUNT
    static void createAccountMenu() {
        System.out.print("Full name: ");
        String name = input.nextLine();
        System.out.print("Phone number: ");
        String phone = input.next();
        System.out.print("First deposit: ");
        double deposit = input.nextDouble();

        if (deposit < 0) {
            System.out.println("Deposit cannot be negative.");
            return;
        }
        Customer customer = new Customer(name, phone);
        Account acc = bank.createAccount(customer, deposit);
        System.out.println("Account created! Your account number is: " + acc.getAccountNumber());
        System.out.println("Now choose option 2 to register for online banking.");
    }

    // 2. REGISTER FOR ONLINE BANKING
    static void registerMenu() {
        System.out.print("Account number: ");
        int accountNumber = input.nextInt();
        System.out.print("Choose a username (one word): ");
        String username = input.next();
        System.out.print("Choose a 4-digit PIN: ");
        int pin = input.nextInt();

        if (bank.register(accountNumber, username, pin)) {
            System.out.println("Registered successfully. You can now log in.");
        } else {
            System.out.println("Registration failed. Check the account number, the PIN (4 digits),");
            System.out.println("and make sure the username is new and the account is not registered yet.");
        }
    }

    // 3. LOG IN
    static void loginMenu() {
        System.out.print("Username: ");
        String username = input.next();
        System.out.print("PIN: ");
        int pin = input.nextInt();

        OnlineUser user = bank.login(username, pin);
        if (user == null) {
            System.out.println("Wrong username or PIN.");
        } else {
            System.out.println("Welcome, " + user.getAccount().getOwner().getName() + "!");
            userMenu(user);
        }
    }

    // The menu after logging in
    static void userMenu(OnlineUser user) {
        Account acc = user.getAccount();
        int choice;
        do {
            System.out.println("\n       ===================================");
            System.out.println("         1. MY ACCOUNT       6. EXCHANGE RATE");
            System.out.println("         2. TRANSFER         7. CHANGE PIN");
            System.out.println("         3. CASH OUT         8. DONATION");
            System.out.println("         4. BALANCE          9. SUPPORT");
            System.out.println("         5. DEPOSIT          0. LOG OUT");
            System.out.println("       ===================================");
            System.out.print("ENTER AN OPTION: ");
            choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("--------------------------------------------");
                    System.out.println(" Name: " + acc.getOwner().getName());
                    System.out.println(" Account number: " + acc.getAccountNumber());
                    System.out.println(" Current balance: " + acc.getBalance());
                    System.out.println("--------------------------------------------");
                    break;
                case 2:
                    System.out.print("Receiver account number: ");
                    int receiver = input.nextInt();
                    System.out.print("Amount: ");
                    double amount = input.nextDouble();
                    if (acc.transferTo(bank.findAccount(receiver), amount)) {
                        System.out.println("Transfer successful.");
                    } else {
                        System.out.println("Transfer failed. Check the account number and your balance.");
                    }
                    break;
                case 3:
                    System.out.print("Amount to cash out: ");
                    double cash = input.nextDouble();
                    if (acc.withdraw(cash)) {
                        System.out.println("Please take your cash.");
                    } else {
                        System.out.println("Invalid amount or not enough balance.");
                    }
                    break;
                case 4:
                    System.out.println("Balance: " + acc.getBalance());
                    break;
                case 5:
                    System.out.print("Amount to deposit: ");
                    double money = input.nextDouble();
                    if (acc.deposit(money)) {
                        System.out.println("Deposit successful.");
                    } else {
                        System.out.println("Invalid amount.");
                    }
                    break;
                case 6:
                    showExchangeRates();
                    break;
                case 7:
                    System.out.print("Enter old PIN: ");
                    int oldPin = input.nextInt();
                    System.out.print("Enter new 4-digit PIN: ");
                    int newPin = input.nextInt();
                    if (user.changePin(oldPin, newPin)) {
                        System.out.println("PIN changed.");
                    } else {
                        System.out.println("Could not change PIN.");
                    }
                    break;
                case 8:
                    donate(acc);
                    break;
                case 9:
                    showSupport();
                    break;
                case 0:
                    System.out.println("Logged out.");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
                    break;
            }
        } while (choice != 0);
    }

    // 6. EXCHANGE RATE
    static void showExchangeRates() {
        System.out.println("--------------------------------------------");
        System.out.println("  TODAY'S MARKET RATE (01/12/2026)");
        System.out.println("--------------------------------------------");
        System.out.println("  1 USD = 167.67 ETB");
        System.out.println("  1 EUR = 175.40 ETB");
        System.out.println("  1 GBP = 201.20 ETB");
        System.out.println("  1 SAR =  44.71 ETB");
        System.out.println("  1 AED =  45.65 ETB");
        System.out.println("--------------------------------------------");
    }

    // 9. SUPPORT
    static void showSupport() {
        System.out.println("--------------------------------------------");
        System.out.println("  OMEGA ONLINE BANKING - CUSTOMER SUPPORT");
        System.out.println("--------------------------------------------");
        System.out.println("  Call center : 8888 (toll free)");
        System.out.println("  Phone       : +251 11 123 4567");
        System.out.println("  Email       : support@omegabank.com");
        System.out.println("  Working hrs : Mon - Fri, 8:00 AM - 5:00 PM");
        System.out.println("--------------------------------------------");
    }

    // 8. DONATION
    static void donate(Account from) {
        System.out.println("--------------------------------------------");
        System.out.println("DONATE TO:");
        System.out.println(" 1. MEKEDONIYA");
        System.out.println(" 2. MUDAY");
        System.out.println(" 3. GERGESON");
        System.out.println(" 4. OTHER");
        System.out.println(" 0. CANCEL");
        System.out.println("--------------------------------------------");
        System.out.print("Enter an option: ");
        int option = input.nextInt();

        if (option == 0) {
            return;
        }
        Account charity = bank.getDonationAccount(option);
        if (charity == null) {
            System.out.println("Invalid option.");
            return;
        }
        System.out.print("Amount to donate: ");
        double amount = input.nextDouble();
        if (from.transferTo(charity, amount)) {
            System.out.println("Thank you! You donated " + amount + " ETB to "
                    + charity.getOwner().getName() + ".");
            System.out.println("Your new balance: " + from.getBalance());
        } else {
            System.out.println("Donation failed. Invalid amount or not enough balance.");
        }
    }
}