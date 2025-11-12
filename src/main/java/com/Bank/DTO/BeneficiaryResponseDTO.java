package com.Bank.DTO;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BeneficiaryResponseDTO {
	
	private String beneficiaryname;
	private Long beneficiaryAccountNumber;
    private String bankName;
    private String ifscode;
	private String phonenumber;
	@CreationTimestamp
	private LocalDateTime createdAt;
	private String message;

}
