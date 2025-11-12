package com.Bank.Model;


import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.Bank.Enums.TransactionType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Transaction")
public class Transaction {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "transactionId")
	private Long transactionId;
	@Column(name = "balanceAfterTxn")
	private Double balanceAfterTxn;
	@Enumerated(EnumType.STRING)
	private TransactionType transactiontype;
	private Double amount;
	private String transactionDescrption;
	@CreationTimestamp
	private LocalDateTime creaDateTime;

	@ManyToOne
	@JoinColumn(name = "account_id")
	private Account account;

}
