package com.Abstraction;


abstract class Bank{
    int accountNumber;
    String holderName;

    Bank(int accountNumber, String holderName) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
    }

    abstract void calculateInterest();
}

class SavingsAccount extends Bank{

    SavingsAccount(int accountNumber, String holderName) {
        super(accountNumber, holderName);
    }

    @Override
    void calculateInterest() {
        System.out.println("Savings Account Interest: 5%");
    }
}

class CurrentAccount extends Bank {

    CurrentAccount(int accountNumber, String holderName) {
        super(accountNumber, holderName);
    }

    @Override
    void calculateInterest() {
        System.out.println("Current Account Interest: 2%");
    }
}

public class BankAccount {
    public static void main(String[] args) {

        SavingsAccount s =
            new SavingsAccount(101, "Ram");

        CurrentAccount c =
            new CurrentAccount(102, "Ravi");

        System.out.println("Account Number: " + s.accountNumber);
        System.out.println("Holder Name: " + s.holderName);
        s.calculateInterest();

        System.out.println();

        System.out.println("Account Number: " + c.accountNumber);
        System.out.println("Holder Name: " + c.holderName);
        c.calculateInterest();
    }
}

