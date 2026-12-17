package com.inheritance;

public class OneDrive extends Storage{
	public OneDrive(int accountID,String  userName,String email,double totalStorage,double usedStorage)
	{
		super(accountID,userName,email,totalStorage,usedStorage);
				
	}
	public void type(String accountType,String storageLimit,
			String upploadRestrictions,
			String monthlySubCharges)
	{
		super.type(accountType,storageLimit,
				upploadRestrictions,
				monthlySubCharges);
	}


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//OneDrive od=new OneDrive();
		
	}

}
