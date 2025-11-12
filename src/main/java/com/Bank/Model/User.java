package com.Bank.Model;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
@Table(name = "Users")
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Long id;

	@NotNull(message = "name cannot be null")
	@Column(name = "name", nullable = false)
	private String name;

	@NotNull(message = "age cannot be null")
	@Column(name = "age", nullable = false)
	private int age;

	@NotNull(message = "email cannot be null")
	@Column(name = "email", nullable = false)
	private String email;
	
	@NotNull(message = "password cannot be null")
	@Column(name = "password" , nullable = false)
	private String password;

	@NotNull(message = "phonenumber cannot be null")
	@Column(name = "phonenumber", nullable = false)
	private String phonenumber;

	@CreationTimestamp
	private LocalDateTime createdAt;

	@Column(name = "updated_at")
	private LocalDateTime updatedAt;

	// ✅ One User → Many Accounts
	@OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
	private java.util.List<Account> accounts;
	
	 // ✅ One User → Many Beneficiaries
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Beneficiary> beneficiaries;
	
	
	
}
