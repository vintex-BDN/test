import java.util.*;

// ==========================================================
// PRE-REQUISITES: EXCEPTIONS & INTERFACE
// (We define these first so the Account class can use them)
// ==========================================================

// --- Question 4 (Exception Part) ---
// "Modify the setBalance() method to throw a custom lowDepositException..." 
class LowDepositException extends Exception {
    public LowDepositException(double amount) {
        super("LowDepositException: Balance is " + amount + ". Minimum required is 500.");
    }
}

// --- Question 8 (Exception Part) ---
// "...throws a custom Insufficient BalanceException if not." 
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

// --- Question 7 ---
// "Create an interface Transaction with methods: sendMoney... receiveMoney..." 
interface Transaction {
    void sendMoney(double amount, String receiverAcc) throws InsufficientBalanceException;
    void receiveMoney(double amount, String senderAcc);
}

// ==========================================================
// CLASS HIERARCHY (The Core Answers)
// ==========================================================

// --- Question 1 ---
// "Create an abstract class Account..." 
abstract class Account implements Transaction {

    // --- Question 2 ---
    // "Add these private attributes... accNumber... holderName... balance" 
    private int accNumber;
    private String holderName;
    protected double balance; // protected allows subclasses to access it easily

    // --- Question 3 ---
    // "Create a constructor... that accepts all 3 attributes and sets them." 
    public Account(int accNumber, String holderName, double balance) {
        this.accNumber = accNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    // --- Question 4 ---
    // "Add getter and setter methods for all attributes." 
    public int getAccNumber() { return accNumber; }
    public void setAccNumber(int accNumber) { this.accNumber = accNumber; }

    public String getHolderName() { return holderName; }
    public void setHolderName(String holderName) { this.holderName = holderName; }

    public double getBalance() { return balance; }

    // "Modify the setBalance() method to throw a custom lowDepositException..." 
    public void setBalance(double balance) throws LowDepositException {
        if (balance < 500) {
            throw new LowDepositException(balance);
        }
        this.balance = balance;
    }

    // --- Question 5 ---
    // "Add an abstract method currentBalance()... Overload it as currentBalance (String date, String currency)..." 
    abstract void currentBalance();

    public void currentBalance(String date, String currency) {
        System.out.println("Date: " + date);
        System.out.println("Currency: " + currency);
        System.out.println("Balance: " + balance);
    }

    // --- Question 8 ---
    // "Implement Transaction in the Account class... sendMoney()... receiveMoney()..." 
    @Override
    public void sendMoney(double amount, String receiverAcc) throws InsufficientBalanceException {
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient Balance! You have " + balance + " but tried to send " + amount);
        }
        balance -= amount;
        System.out.println("Sent " + amount + " to " + receiverAcc + ". Remaining Balance: " + balance);
    }

    @Override
    public void receiveMoney(double amount, String senderAcc) {
        balance += amount;
        System.out.println("Received " + amount + " from " + senderAcc + ". New Balance: " + balance);
    }
}

// --- Question 6 ---
// "Create a subclass Savings Account that extends the Account class... Add private attribute interestRate..." 
class SavingsAccount extends Account {
    private double interestRate;

    // "Implement a constructor, getter, and setter for this attribute." 
    public SavingsAccount(int accNumber, String holderName, double balance, double interestRate) {
        super(accNumber, holderName, balance); // Passes data up to Account constructor
        this.interestRate = interestRate;
    }

    public double getInterestRate() { return interestRate; }
    public void setInterestRate(double interestRate) { this.interestRate = interestRate; }

    // "Override current Balance() to print: Current savings account balance..." 
    @Override
    void currentBalance() {
        System.out.println("Current savings account balance: " + balance);
    }
}

// ==========================================================
// MAIN EXECUTION (Testing the Code)
// ==========================================================

// --- Question 9 ---
// "Create a main method..." 
public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("--- LAB FINAL TEST ---");

            // 1. "Create a SavingsAccount object with initial data." 
            SavingsAccount myAccount = new SavingsAccount(59, "Student Name", 20.0, 5.0);
            
            // 2. "Demonstrate both versions of currentBalance() methods." 
            myAccount.currentBalance(); // The overridden version
            myAccount.currentBalance("08-Dec-2025", "Taka"); // The overloaded version

            // 3. "Try sending money that causes the InsufficientBalanceException." 
            // First, let's do a valid transaction to show it works
            myAccount.sendMoney(500, "Friend's Acc");

            // Now, force the error (We have ~1500 left, but try to send 5000)
            System.out.println("\nAttempting to send too much money...");
            myAccount.sendMoney(5000, "Scammer's Acc");

        } catch (InsufficientBalanceException e) {
            // "Catch and display the exception message." 
            System.out.println(">> EXCEPTION CAUGHT: " + e.getMessage());
        } catch (Exception e) {
            System.out.println(">> GENERAL ERROR: " + e.getMessage());
        }
    }
}
