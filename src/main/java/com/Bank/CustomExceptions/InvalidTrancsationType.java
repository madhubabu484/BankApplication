package com.Bank.CustomExceptions;

public class InvalidTrancsationType extends RuntimeException {
	
	public InvalidTrancsationType(String message)
	{
		super(message);
	}

}
