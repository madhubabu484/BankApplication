package com.Bank.CustomExceptions;

public class UserIsNotFound extends RuntimeException {
	
	public UserIsNotFound(String message)
	{
		super(message);
	}

}
