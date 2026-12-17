package com.inheritance;

public class Storage {
	private int accountID;
	private String  userName;
	private String email;
	private double totalStorage;
	private double usedStorage;
	String accountType;
	String storageLimit;
	String upploadRestrictions;
	String monthlySubCharges;
	public int getaccountID()
	{
		return accountID;
	}
	public void setaccountID(int accountID)
	{
		this.accountID=accountID;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public double getTotalStorage() {
		return totalStorage;
	}
	public void setTotalStorage(double totalStorage) {
		this.totalStorage = totalStorage;
	}
	public double getUsedStorage() {
		return usedStorage;
	}
	public void setUsedStorage(double usedStorage) {
		this.usedStorage = usedStorage;
	}
	public Storage(int accountID,
	String  userName,
	String email,
	double totalStorage,double usedStorage)
	{
		this.accountID=accountID;
		this.userName=userName;
		this.email=email;
		this.totalStorage=totalStorage;
		this.usedStorage=usedStorage;
		
		
	}
	public void type(String accountType,String storageLimit,
	String upploadRestrictions,
	String monthlySubCharges)
	{
		if(accountType=="Free Account")
		{
			this.storageLimit=storageLimit;
			this.upploadRestrictions=upploadRestrictions;
			this.monthlySubCharges=monthlySubCharges;
		}
		else if(accountType=="Premium Account")
		{
			this.storageLimit=storageLimit;
			this.upploadRestrictions=upploadRestrictions;
			this.monthlySubCharges=monthlySubCharges;
		}
		else
		{
			this.storageLimit=storageLimit;
			this.upploadRestrictions=upploadRestrictions;
			this.monthlySubCharges=monthlySubCharges;
		}
		System.out.println("storage Limit:"+storageLimit);
		System.out.println("uppload Restrictions:"+upploadRestrictions);
		System.out.println("monthly SubCharges:"+monthlySubCharges);
	}

}
