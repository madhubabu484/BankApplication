package com.Bank.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Bank.DTO.BeneficiaryRequestDTO;
import com.Bank.DTO.BeneficiaryResponseDTO;
import com.Bank.DTO.UserAndBeneficiaryrequestdto;
import com.Bank.DTO.UserRequestDto;
import com.Bank.Model.Beneficiary;
import com.Bank.Service.BeneficiaryServiceImpl;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/v1/benificiary")
public class BenecifiaryController {

	@Autowired
	private BeneficiaryServiceImpl beneficiaryserviceimpl;

	@PostMapping("/addbenificiary")
	public ResponseEntity<BeneficiaryResponseDTO> addBeneficiary(
	        @Valid @RequestBody UserAndBeneficiaryrequestdto request) {

	    BeneficiaryResponseDTO response = beneficiaryserviceimpl.addnewBeneficiary(
	          request.getBeneficiarydetails(), request.getUser());

	    return ResponseEntity.ok(response);
	}
	
	   @GetMapping("/getbyaccountnumber/{accountnumber}")
	    public ResponseEntity<Beneficiary> getBytheAccountNumber(@PathVariable("accountnumber")  Long beneficiaryAccountNumber)
	    {
	    	Beneficiary beneficiary = beneficiaryserviceimpl.beneficiaryAccountNumber(beneficiaryAccountNumber);
	    	return ResponseEntity.ok(beneficiary);
	    }
	   
	   @GetMapping("/allBeneficiaries")
	    public ResponseEntity<List<BeneficiaryResponseDTO>> getAllBeneficiaries() {
	        List<BeneficiaryResponseDTO> responseList = beneficiaryserviceimpl.findAllBeneficiaries();
	        return ResponseEntity.ok(responseList);
	    }
}
