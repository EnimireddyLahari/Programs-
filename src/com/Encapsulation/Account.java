package com.Encapsulation;

public class Account {
	private int accnum;
	private String accholdername;
	private double balance;
	public Account(int accnum,String accholdername,double balance)
	{
		this.accnum=accnum;
		this.accholdername=accholdername;
		this.balance=balance;
	}
	public int getAccnum() {
		return accnum;
	}
	public void setAccnum(int accnum) {
		this.accnum = accnum;
	}
	public String getAccholdername() {
		return accholdername;
	}
	public void setAccholdername(String accholdername) {
		this.accholdername = accholdername;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public double depositMoney(double amount)
	{ 
		if(amount>0)
		{
			balance=balance+amount;
		}
		
		return balance;
	}
	public double withdraw(int amount)
	{
		if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println(balance);
        } else {
            System.out.println("Insufficient balance or invalid amount");
        }
		return balance;
	}
	public void display()
	{
		System.out.println(accnum);
		System.out.println(accholdername);
		System.out.println(balance);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Account acc=new Account(24356,"ram",4000);
		acc.depositMoney(20000);
		
		acc.display();
		acc.withdraw(10000);
		
	
		

	}

}
