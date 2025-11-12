package com.Bank.Model;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "beneficiary")
public class Beneficiary {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "beneficiaryId")
	    private Long beneficiaryId;

	    @NotNull(message = "beneficiaryname is cannot be  null")
	    @Column(name = "beneficiaryname", nullable = false)
	    private String beneficiaryname;

	    @NotNull(message = "beneficiaryAccountNumber cannot be Null")
	    @Column(name = "beneficiaryAccountNumber", nullable = false)
	    private Long beneficiaryAccountNumber;
	    
	    @NotNull(message =  "bankName cannot be null")
	    @Column(name = "bankName" , nullable = false)
	    private String bankName;
	    
	    @NotNull(message = "ifsccode is cannot be null" )
	    @Column(name = "ifsccode" , nullable = false)
	    private String ifscode;

	    @NotNull(message = "phonenumber is cannot be Null")
	    @Column(name = "phonenumber", nullable = false)
	    private String phonenumber;

	    @CreationTimestamp
	    private LocalDateTime createdAt;

	    @ManyToOne
	    @JoinColumn(name = "user_id", referencedColumnName = "id")
	    private User user;

}
