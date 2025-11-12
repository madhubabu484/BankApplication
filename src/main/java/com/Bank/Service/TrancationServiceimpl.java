package com.Bank.Service;

import java.util.List;

import javax.security.auth.login.AccountNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.Bank.CustomExceptions.InsufficentFunds;
import com.Bank.CustomExceptions.InvalidTrancsationType;
import com.Bank.DTO.TranactionRequestDto;
import com.Bank.DTO.TrancationResponseDto;
import com.Bank.Enums.TransactionType;
import com.Bank.Model.Account;
import com.Bank.Model.Transaction;
import com.Bank.Repository.AccountRepository;
import com.Bank.Repository.TrancationRepository;

@Service
public class TrancationServiceimpl implements TrancationService {

	@Autowired
	private TrancationRepository TrancationRepository;

	@Autowired
	private AccountRepository accountrepository;

	@Autowired
	@Qualifier("emailNotificationService")
	EmailNotificationService emailNotificationService;

	@Override
	public TrancationResponseDto savetrancation(TranactionRequestDto requestdto, Long accountNumber) {

		Account account = accountrepository.findById(accountNumber)
				.orElseThrow(() -> new RuntimeException("Account not found: " + accountNumber));

		Double amount = Math.abs(requestdto.getAmount());// ✅ Get transaction amount

		// 2️⃣ Check type: Debit or Credit
		if (requestdto.getTransactiontype() == TransactionType.DEBIT) {
			if (account.getBalance() < amount) {
				throw new InsufficentFunds("Insufficient Balance");
			}
			account.setBalance(account.getBalance() - amount);
		}

		else if (requestdto.getTransactiontype() == TransactionType.CREDIT) {

			account.setBalance(account.getBalance() + amount);

		}

		else {
			throw new InvalidTrancsationType("Invalid Transcastion Type :" + amount);
		}
		// 3️⃣ Save updated account balance
		accountrepository.save(account);

		// 4️⃣ Save transaction entry
		Transaction transaction = new Transaction();
		transaction.setAccount(account);
		transaction.setTransactiontype(requestdto.getTransactiontype());
		transaction.setBalanceAfterTxn(account.getBalance());
		transaction.setAmount(requestdto.getAmount());
		transaction.setTransactionDescrption(requestdto.getTransactionDescrption());

		Transaction tsc = TrancationRepository.save(transaction);

		// 5️⃣ Prepare response
		TrancationResponseDto response = new TrancationResponseDto();
		response.setTransactionId(tsc.getTransactionId());
		response.setBalanceAfterTxn(tsc.getBalanceAfterTxn());
		response.setTransactionDescrption(tsc.getTransactionDescrption());
		response.setTransactionType(tsc.getTransactiontype());
		response.setAmount(tsc.getAmount());
		response.setMessage("✅ Transaction Successful Created");

		return response;
	}

	@Override
	public List<Transaction> getLastTwominiStatements(Long AcountNumber, Account account)
			throws AccountNotFoundException {
		Account acc = accountrepository.findByaccountNumber(AcountNumber)

				.orElseThrow(() -> new AccountNotFoundException(
						"Account Number is Not Found with the Based on the AccountNumber :" + account));

		return TrancationRepository.findTop2ByAccountOrderByCreaDateTimeDesc(account);

	}
}