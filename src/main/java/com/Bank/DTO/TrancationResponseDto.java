package com.Bank.DTO;

import com.Bank.Enums.TransactionType;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TrancationResponseDto {

	private String message;
	private Long transactionId;
	private Double balanceAfterTxn;
	@Enumerated(EnumType.STRING)
	private TransactionType transactionType;
	private String transactionDescrption;
	private Double amount;

}
