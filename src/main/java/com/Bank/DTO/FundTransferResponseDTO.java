package com.Bank.DTO;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.Bank.Enums.FundtransferType;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

public class FundTransferResponseDTO {

	
	
	@Enumerated(EnumType.STRING)
	private FundtransferType fundtransfertype;
	private Long senderacountNumber;
	private Long reciveraccountNumber;
	@CreationTimestamp
	private LocalDateTime createDateTime;
	private String message;
}
