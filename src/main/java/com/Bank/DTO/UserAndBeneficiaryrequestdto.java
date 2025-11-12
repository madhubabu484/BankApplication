package com.Bank.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserAndBeneficiaryrequestdto {
	private UserRequestDto user;
    private BeneficiaryRequestDTO beneficiarydetails;

}