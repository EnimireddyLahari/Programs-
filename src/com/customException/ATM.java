package com.customException;
class CardExpiredException extends Exception
{
	public CardExpiredException(String msg)
	{
		super(msg);
	}
	
}
public class ATM {
	public static void transaction(boolean card) throws CardExpiredException
	{
		if(card==false)
		{
			throw new CardExpiredException("your card is expired");
		}
		System.out.println("you can do trasaction");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			transaction(false);
		} catch (CardExpiredException e) {
			// TODO Auto-generated catch block
			System.out.println(e.getMessage());
		}
		System.out.println("program finished");

	}

}
