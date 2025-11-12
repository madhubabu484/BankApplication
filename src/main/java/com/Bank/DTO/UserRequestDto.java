package com.Bank.DTO;

import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class UserRequestDto {
	
    private Long id;
	private String name;
	private String email;
	private String password;
	private int age;
	private String phonenumber;
	@CreationTimestamp
	private LocalDate create;
	private AccountRequestDto accountdetails;
	private BeneficiaryRequestDTO beneficiarydetails;



}
