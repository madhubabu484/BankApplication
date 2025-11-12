package com.Bank.DTO;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.Bank.Model.User;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BeneficiaryRequestDTO {
	private Long beneficiaryId;
	private String beneficiaryname;
    private Long beneficiaryAccountNumber;
    private String bankName;
    private String ifscode;
	private String phonenumber;
	private LocalDateTime createdAt;
	private User users;

}
