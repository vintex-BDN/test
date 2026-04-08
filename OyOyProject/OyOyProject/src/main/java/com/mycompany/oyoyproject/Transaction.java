package com.mycompany.oyoyproject;

public interface Transaction {
    void deposit(double amount);
    double withdraw(double amount);
    void sendMoney(String accNumber, double amount);
}
