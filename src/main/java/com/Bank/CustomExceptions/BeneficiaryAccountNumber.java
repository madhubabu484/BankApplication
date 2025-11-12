package com.Bank.CustomExceptions;

public class BeneficiaryAccountNumber  extends RuntimeException{
	
	public BeneficiaryAccountNumber(String message)
	{
		super(message);
	}

}
