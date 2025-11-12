package com.Bank.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Bank.DTO.AccountRequestDto;
import com.Bank.DTO.AccountResponseDto;
import com.Bank.Service.AccountServiceimpl;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1")
public class AccountController {

	@Autowired
	private AccountServiceimpl accountserviceimpl;

	@PostMapping("/Create")
	public ResponseEntity<AccountResponseDto> addnewaccount(@Valid @RequestBody AccountRequestDto dto) {
		AccountResponseDto response = accountserviceimpl.Createaccount(dto);
		return ResponseEntity.ok(response);
	}

	@PostMapping("/depositmoney")
	public ResponseEntity<AccountResponseDto> depositmoney(@RequestBody AccountRequestDto dto) {
		// Get account number and amount from request DTO
		Long accountNumber = dto.getAccountNumber();
		Double amount = dto.getBalance(); // assuming 'balance' field used to send deposit amount

		// Call service layer
		AccountResponseDto responseDto = accountserviceimpl.Deposit(accountNumber, amount);

		return ResponseEntity.ok(responseDto);
	}
	@PostMapping("/withdrawmoney")
	public ResponseEntity<AccountResponseDto> withdrawmoney(@RequestBody AccountRequestDto requestdto) {
		AccountResponseDto responseDto = accountserviceimpl.WithDraw(requestdto.getAccountNumber(),
				requestdto.getBalance(), requestdto.getAmount());

		return ResponseEntity.ok(responseDto);
	}
	
	@GetMapping("/findallaccounts")
	public ResponseEntity<List<AccountResponseDto>> findAllaccounts()
	{
		List<AccountResponseDto> dto = accountserviceimpl.findAllaccounts();	
				return ResponseEntity.ok(dto);
	}
}
