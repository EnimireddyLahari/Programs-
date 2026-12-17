package com.inheritance;

public class BankAccountt {
	 int accountNumber;
	 String accountHolderName;
	 double accountBalance;

	    public BankAccountt(int accountNumber, String accountHolderName, double accountBalance)
	    {
	        this.accountNumber = accountNumber;
	        this.accountHolderName = accountHolderName;
	        this.accountBalance = accountBalance;
	    }

	    public void calculateInterest()
	    {
	        System.out.println("Interest calculation");
	    }

	    public void displayDetails()
	    {
	        System.out.println("Account Number: " + accountNumber);
	        System.out.println("Account Holder: " + accountHolderName);
	        System.out.println("Account Balance: " + accountBalance);
	    }
	}


