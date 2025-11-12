package com.Bank.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Bank.Model.Account;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {

	Optional<Account> findByifscodeOrAccountNumber(String ifscode, Long accountNumber);
	Optional<Account> findByaccountNumber(Long accountNumber);



}
