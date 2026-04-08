package com.mycompany.oyoyproject;

public abstract class Account {
    String ownerName;
    String accNumber;
    private String accId;
    double balance;

    public Account(String ownerName, String accNumber, String accId, double balance) {
        this.ownerName = ownerName;
        this.accNumber = accNumber;
        this.accId = accId;
        this.balance = balance;
    }

    abstract public double getBalance();
    abstract public void setBalance(double balance);
    abstract public String getOwnerName();
    abstract public void setOwnerName(String ownerName);
    abstract public String getAccNumber();
    abstract public void setAccNumber(String accNumber);
    abstract public String getAccId();
    abstract public void setAccId(String accId);
    
}
