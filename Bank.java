/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bank;

/**
 *
 * @author Aubrey Rose Doromal
 */
import java.util.ArrayList;

class Account {
    String accountNumber, customerName;
    double balance;
    Account(String accNum, String name, double bal) {
        accountNumber = accNum;
        customerName = name;
        balance = bal;
    }
    public void deposit(double amount) { 
        balance += amount; }
    boolean withdraw(double amount) {
        if (balance >= amount) { 
            balance -= amount; return true; }
        return false;
    }
    public String toString() {
        return accountNumber + " - " + customerName + " (Pesos" + balance + ")";
    }
}
public class Bank {
    ArrayList<Account> accounts = new ArrayList<>();
    void add(Account a) { accounts.add(a); }
    void remove(String accNum) { accounts.removeIf(a -> a.accountNumber.equals(accNum)); }
    Account find(String accNum) {
        for (Account a : accounts) if (a.accountNumber.equals(accNum)) return a;
        return null;
    }
    public void deposit(String accNum, double amt) {
        Account a = find(accNum);
        if (a != null) a.deposit(amt);
    }
    public void withdraw(String accNum, double amt) {
        Account a = find(accNum);
        if (a != null) a.withdraw(amt);
    }
    public void show() {
        for (Account a : accounts) System.out.println(a);
    }
    public static void main(String[] args) {
        Bank bank = new Bank();
        bank.add(new Account("1", "IAN", 1000));
        bank.add(new Account("2", "GO", 500));

        bank.show();
        bank.deposit("", 500);
        bank.withdraw("", 200);
        bank.remove("");
        System.out.println("\nfinal ressult of transaction :");
        bank.show();
    }
}
