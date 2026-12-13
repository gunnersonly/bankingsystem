/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bankingsystem;

// The online banking login (username + PIN) of one account
public class OnlineUser {

    private String username;
    private int pin;
    private Account account;   // relation: an OnlineUser HAS an Account

    public OnlineUser(String username, int pin, Account account) {
        this.username = username;
        this.pin = pin;
        this.account = account;
    }

    public String getUsername() {
        return username;
    }

    public Account getAccount() {
        return account;
    }

    public boolean checkPin(int enteredPin) {
        return pin == enteredPin;
    }

    // Change the PIN if the old PIN is right and the new PIN has 4 digits
    public boolean changePin(int oldPin, int newPin) {
        if (oldPin == pin && newPin >= 1000 && newPin <= 9999) {
            pin = newPin;
            return true;
        }
        return false;
    }
}