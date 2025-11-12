package com.Bank.Service;

import java.util.List;

import com.Bank.DTO.AccountRequestDto;
import com.Bank.DTO.AccountResponseDto;

public interface AccountService {
	
	
	AccountResponseDto Createaccount(AccountRequestDto dto);
	
	AccountResponseDto  Deposit(Long acccountNumber, Double amount);
	
	AccountResponseDto  WithDraw(Long accountNumber, Double balance , Double amount);
	
	AccountResponseDto UpdateByid(String isfcode,Long accountnumber);
	List<AccountResponseDto> findAllaccounts();


}
