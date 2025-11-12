
package com.Bank.Model;

import java.util.List;

import com.Bank.Enums.AccountType;
import com.Bank.Enums.AcoountStatus;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "accounts")
public class Account {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long accountNumber;

	@NotNull(message = "bankname Cannot be null")
	@Column(name = "bankname", nullable = false)
	private String bankname;

	@NotNull(message = "balance cannot be null")
	@Column(name = "balance", nullable = false)
	private Double balance;

	@NotNull(message = "ifscode is Cannot be null ")
	@Column(name = "ifscode", nullable = false)
	private String ifscode;

	@Enumerated(EnumType.STRING)
	private AcoountStatus accountstatus;

	@Enumerated(EnumType.STRING)
	private AccountType accounttype;

	@NotNull(message = "accountdescription cannot be null")
	@Column(name = "New savings account for salary", nullable = false)
	private String accountdescription ;
	@ManyToOne
	@JoinColumn(name = "user_id", referencedColumnName = "id")
	private User user;
	
	@OneToMany(mappedBy = "account", cascade = CascadeType.ALL)
    private List<Transaction> transactions;
	

	

}
