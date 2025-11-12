package com.Bank.Model;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.Bank.Enums.FundtransferType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "FundTransfer")
public class FundTransfer {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "fundtransferid")
	private Long fundtransferID;
	@Enumerated(EnumType.STRING)
	private FundtransferType fundtransfertype;
	@NotNull(message = "senderacountNumber is cannot be null")
	@Column(name = "senderacountNumber", nullable = false)
	private Long senderacountNumber;
	@NotNull(message = "reciveraccountNumber cannot be null")
	@Column(name = "reciveraccountNumber" , nullable = false)
	private Long reciveraccountNumber;
	@CreationTimestamp
	private LocalDateTime createDateTime;
		
	

}
