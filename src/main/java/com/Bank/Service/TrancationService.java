package com.Bank.Service;

import java.util.List;

import javax.security.auth.login.AccountNotFoundException;

import org.springframework.stereotype.Service;

import com.Bank.DTO.TranactionRequestDto;
import com.Bank.DTO.TrancationResponseDto;
import com.Bank.Model.Account;
import com.Bank.Model.Transaction;

@Service
public interface TrancationService {
	
	
	 TrancationResponseDto   savetrancation(TranactionRequestDto requestdto ,  Long accountNumber);
	 
	 public  List<Transaction> getLastTwominiStatements(Long AcountNumber , Account account) throws AccountNotFoundException;
	 
	 
	
	

}
