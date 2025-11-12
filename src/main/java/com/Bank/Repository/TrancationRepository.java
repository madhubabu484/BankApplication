package com.Bank.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Bank.Model.Account;
import com.Bank.Model.Transaction;

@Repository
public interface TrancationRepository  extends JpaRepository<Transaction, Long>{
	
	
	public List<Transaction> findTop2ByAccountOrderByCreaDateTimeDesc(Account account);

	
	
	

}
