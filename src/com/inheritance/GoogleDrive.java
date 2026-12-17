package com.inheritance;

public class GoogleDrive extends Storage{
	public GoogleDrive(int accountID,String  userName,String email,double totalStorage,double usedStorage)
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

}
