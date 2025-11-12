package com.Bank.Controller;

import java.util.List;

import javax.security.auth.login.AccountNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Bank.DTO.TranactionRequestDto;
import com.Bank.DTO.TrancationResponseDto;
import com.Bank.Model.Account;
import com.Bank.Model.Transaction;
import com.Bank.Service.TrancationServiceimpl;


@RestController // It is used to Create the Response Object and send to the Client
@RequestMapping("/api/v1/trancation")
public class TrancationController {
	
	
	@Autowired
	private TrancationServiceimpl Trancationserviceimpl;
	
	@PutMapping("/saveTrancation/{accountnumber}")
	public ResponseEntity<TrancationResponseDto> savetrancation(@RequestBody TranactionRequestDto dto , @PathVariable("accountnumber") Long accountNumber)
	{
		TrancationResponseDto responsedto =  Trancationserviceimpl.savetrancation(dto, accountNumber);
		 return ResponseEntity.ok(responsedto);
	}
	
	     @GetMapping("/last3transaction/{accountNumber}")
         public ResponseEntity<List<Transaction>> getthelast3Ministatements(@PathVariable("accountNumber") Long accountNumber , Account account) throws AccountNotFoundException
         {
	    	 List<Transaction>  transaction = Trancationserviceimpl.getLastTwominiStatements(accountNumber, account);
	    	return ResponseEntity.ok(transaction);
	    	     
	    	       
         }

}
