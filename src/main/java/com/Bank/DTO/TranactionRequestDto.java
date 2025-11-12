package com.Bank.DTO;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.Bank.Enums.TransactionType;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TranactionRequestDto {
	private Long transactionId;
	private Double balanceAfterTxn;
	@Enumerated(EnumType.STRING)
	private TransactionType transactiontype;
	private Double amount;
	private String transactionDescrption;
	@CreationTimestamp
	private LocalDateTime creaDateTime;
	
	

}
