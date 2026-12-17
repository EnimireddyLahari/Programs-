package com.customException;
class InsufficientquantException extends Exception{
	public InsufficientquantException(String msg)
	{
		super(msg);
	}
}
public class Shopping {
	static int avblequant=500;
	public static void quantity(int quant) throws InsufficientquantException
	{
		if(quant>avblequant)
		{
			throw new InsufficientquantException("the stock is unavailable");
		}
		System.out.println("your order is ready");
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			quantity(700);
		}
		catch(InsufficientquantException e)
		{
			System.out.println(e.getMessage());
		}
		System.out.println("program finished");

	}

}
