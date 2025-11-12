package com.Bank.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.Bank.DTO.BeneficiaryRequestDTO;
import com.Bank.DTO.BeneficiaryResponseDTO;
import com.Bank.DTO.UserRequestDto;
import com.Bank.Model.Beneficiary;

@Service
public interface BeneficiaryService {
	

	BeneficiaryResponseDTO addnewBeneficiary(BeneficiaryRequestDTO requestdto , UserRequestDto dto);
	
	Beneficiary beneficiaryAccountNumber(Long beneficiaryAccountNumber);
	
	List<BeneficiaryResponseDTO> findAllBeneficiaries();
}
