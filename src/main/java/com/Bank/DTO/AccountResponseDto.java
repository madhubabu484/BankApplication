package com.Bank.DTO;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;

import com.Bank.Enums.AccountType;
import com.Bank.Enums.AcoountStatus;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountResponseDto   {
	
	private Long accountId;
	private Long accountNumber;
	private String bankname;
	private Double balance;
	private Double amount;
	private String ifscode;
	@Enumerated(EnumType.STRING)
	private AcoountStatus accountstatus;
	@Enumerated(EnumType.STRING)
	private AccountType accounttype;
	private String accountdescription;
	private String message;

}
