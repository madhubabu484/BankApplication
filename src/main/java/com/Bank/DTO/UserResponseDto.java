package com.Bank.DTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponseDto {
	
	private String message;
	private String name;
	private String email;
	private int age;
	private String phonenumber;
	private AccountResponseDto accountdetails;
	private BeneficiaryResponseDTO beneficiary;
	
		
	}

