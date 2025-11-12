package com.Bank.DTO;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.Bank.Enums.FundtransferType;



public class FundTransferRequestDto {
	
	
	private Long fundtransferID;
	private FundtransferType fundtransfertype;
	private Long senderacountNumber;
	private Long reciveraccountNumber;
	@CreationTimestamp
	private LocalDateTime createDateTime;

}
