package com.Bank.CustomExceptions;

public class AccountNumberNotfound extends RuntimeException {
	
	public AccountNumberNotfound(String message)
	{
		super(message);
	}

}
