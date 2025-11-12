package com.Bank.CustomExceptions;

public class InsufficentFunds extends RuntimeException {
	
	  
	public  InsufficentFunds(String message)
	{
		super(message);
	}

}
