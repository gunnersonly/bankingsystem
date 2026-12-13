/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bankingsystem;

// A bank account. Every account belongs to one Customer.
public class Account {

    private int accountNumber;
    private double balance;
    private Customer owner;   // relation: an Account HAS a Customer

    public Account(int accountNumber, Customer owner, double balance) {
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public Customer getOwner() {
        return owner;
    }

    // Add money. Returns false if the amount is not valid.
    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance = balance + amount;
        return true;
    }

    // Take money out. Returns false if the amount is not valid or too big.
    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance = balance - amount;
        return true;
    }

    // Send money from this account to another account
    public boolean transferTo(Account other, double amount) {
        if (other == null) {
            return false;
        }
        if (withdraw(amount)) {
            other.deposit(amount);
            return true;
        }
        return false;
    }
}