package com.Bank.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Bank.CustomExceptions.AccountNumberNotfound;
import com.Bank.CustomExceptions.InsufficentFunds;
import com.Bank.CustomExceptions.MinimumBalaceRequried;
import com.Bank.DTO.AccountRequestDto;
import com.Bank.DTO.AccountResponseDto;
import com.Bank.Enums.AccountType;
import com.Bank.Model.Account;
import com.Bank.Repository.AccountRepository;

@Service
public class AccountServiceimpl implements AccountService {

	@Autowired
	private AccountRepository accountrepository;

	@Override
	public AccountResponseDto Createaccount(AccountRequestDto dto) {

		Account account = new Account();
		account.setBalance(dto.getBalance());
		account.setAccountdescription(dto.getAccountdescription());
		account.setAccountNumber(dto.getAccountNumber());
		account.setAccounttype(dto.getAccounttype());
		account.setBalance(dto.getBalance());
		account.setIfscode(dto.getIfscode());
		account.setAccountstatus(dto.getAccountstatus());
		account.setBankname(dto.getBankname());
		account.setUser(dto.getUser());
		Account acc = accountrepository.save(account);

		AccountResponseDto response = new AccountResponseDto();
		response.setAccountdescription(acc.getAccountdescription());
		response.setBankname(acc.getBankname());
		response.setAccountNumber(acc.getAccountNumber());
		response.setAccountstatus(acc.getAccountstatus());
		response.setAccounttype(acc.getAccounttype());
		response.setAmount(acc.getBalance());
		response.setBalance(acc.getBalance());
		response.setMessage("Account Created Sucessfully");

		return response;
	}

	@Override
	public AccountResponseDto UpdateByid(String ifscode, Long accountnumber) {

		// STEP : 1 fetch account id Exist or not
		Account account = accountrepository.findByifscodeOrAccountNumber(ifscode, accountnumber)

				.orElseThrow(() -> new RuntimeException("Cannot find the Account ID :" + ifscode));
		// STEP : 2 set Upadte value
		account.setAccounttype(AccountType.CURRENT);

		// STEP : 3 Save inside the Repository Layer
		Account acc = accountrepository.save(account);

		// STEP : 4 Create the Response Object
		AccountResponseDto response = new AccountResponseDto();
		response.setMessage("AccountType is Sucessfully Updated :" + account);
//	    response.setCreatAt(acc.get);

		return response;
	}

	@Override
	public AccountResponseDto Deposit(Long accountNumber, Double amount) {
		// Step : 1 Check the Condition

		if (amount <= 500) {
			throw new RuntimeException("Minimum Deposit Greater than 500 " + amount);
		}

		// Step : 2 Verify the AccountNumber is exist or Not
		Account account = accountrepository.findByaccountNumber(accountNumber).orElseThrow(
				() -> new AccountNumberNotfound("Account Number is Not found with that Number :" + accountNumber));

		// Step 3: Add deposit amount to existing balance
		double newBalance = account.getBalance() + amount;
		account.setBalance(newBalance);
		accountrepository.save(account);

		AccountResponseDto accounteresponsedto = new AccountResponseDto();
		accounteresponsedto.setAccountdescription(account.getAccountdescription());
		accounteresponsedto.setAccountNumber(account.getAccountNumber());
		accounteresponsedto.setBankname(account.getBankname());
		accounteresponsedto.setMessage("Amount Deposit SAucessfully :" + amount);
		return accounteresponsedto;
	}

	@Override
	public AccountResponseDto WithDraw(Long accountNumber, Double balance, Double amount) {

		Double minumumbalanceDouble = 1000d; // it is Local varibale we can declared inside the method or Constructor.

		// STEP 1 : Find AccountNumber Exist or Not
		Account account = accountrepository.findByaccountNumber(accountNumber).orElseThrow(
				() -> new AccountNumberNotfound("Account Number is Not found with that Number :" + accountNumber));

		// STEP 2: Validate the inputs
		if (balance > amount) {
			System.out.println("Sucessfully withDraw form your account :" + balance);
		} else {
			throw new InsufficentFunds("Insufficent Funds Please Check Your Balance   :" + balance);
		}

		// STEP 3 : Validate the Minimum Balance
		if (balance - amount < minumumbalanceDouble) {
			throw new MinimumBalaceRequried("Please Maintain the Minimumbalance for: " + minumumbalanceDouble);
		}

		// STEP 4 : Print the Available Balance After withdraw amount.
		double avaliblebalance = account.getBalance() - amount;
		account.setBalance(avaliblebalance);

		// STEP 4 Save inside the DataBase
		Account acc = accountrepository.save(account);

		// STEP 5 : Create the Response Object
		AccountResponseDto response = new AccountResponseDto();
		response.setAccountdescription(acc.getAccountdescription());
		response.setAccountNumber(acc.getAccountNumber());
		response.setAccountstatus(acc.getAccountstatus());
		response.setAccounttype(acc.getAccounttype());
		response.setAmount(acc.getBalance());
		response.setBankname(acc.getBankname());
		response.setIfscode(acc.getIfscode());
		return response;
	}

	@Override
	public List<AccountResponseDto> findAllaccounts() {

		return accountrepository.findAll().stream().map(accounts -> {
			AccountResponseDto dto = new AccountResponseDto();
			dto.setAccountdescription(accounts.getAccountdescription());
			dto.setAccountNumber(accounts.getAccountNumber());
			dto.setAccountstatus(accounts.getAccountstatus());
			dto.setAccounttype(accounts.getAccounttype());
			dto.setAmount(accounts.getBalance());
			dto.setBalance(accounts.getBalance());
			dto.setBankname(accounts.getBankname());
			dto.setIfscode(accounts.getIfscode());
			dto.setAccountdescription(accounts.getAccountdescription());
			dto.setMessage("All Account Details Sucessfuly Feteched");

			return dto;

		}).collect(Collectors.toList());
	}

}