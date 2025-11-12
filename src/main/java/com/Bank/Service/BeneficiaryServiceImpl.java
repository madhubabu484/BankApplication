package com.Bank.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Bank.CustomExceptions.BeneficiaryAccountNumber;
import com.Bank.CustomExceptions.UserIsNotFound;
import com.Bank.DTO.BeneficiaryRequestDTO;
import com.Bank.DTO.BeneficiaryResponseDTO;
import com.Bank.DTO.UserRequestDto;
import com.Bank.Model.Beneficiary;
import com.Bank.Model.User;
import com.Bank.Repository.BeneficiaryRepository;
import com.Bank.Repository.UserRepository;

@Service
public class BeneficiaryServiceImpl implements BeneficiaryService {

	@Autowired
	private BeneficiaryRepository beneficiaryrepository;

	@Autowired
	private UserRepository userrepository;

	@Override
	public BeneficiaryResponseDTO addnewBeneficiary(BeneficiaryRequestDTO requestdto, UserRequestDto dto) {

		// STEP 1 : Check for User exist or Not
		User user = userrepository.findByid(dto.getId())
				.orElseThrow(() -> new UserIsNotFound("User is Not found with the id :" + dto));
		// STEP 2️ Check for duplicate beneficiary
		boolean exists = beneficiaryrepository.existsByUserAndBeneficiaryAccountNumber(user,
				requestdto.getBeneficiaryAccountNumber());

		if (exists) {
			throw new RuntimeException("Beneficiary with account number " + requestdto.getBeneficiaryAccountNumber()
					+ " already exists for this user.");
		}

		// STEP : 3 Here Add the new Beneficiary
		Beneficiary beneficiary = new Beneficiary();
		beneficiary.setBeneficiaryAccountNumber(requestdto.getBeneficiaryAccountNumber());
		beneficiary.setBankName(requestdto.getBankName());
		beneficiary.setIfscode(requestdto.getIfscode());
		beneficiary.setBeneficiaryname(requestdto.getBeneficiaryname());
		beneficiary.setPhonenumber(requestdto.getPhonenumber());
		beneficiary.setCreatedAt(requestdto.getCreatedAt());
		beneficiary.setUser(user);

		// STEP : 4 SAVE INSide the DataBase.
		Beneficiary benefc = beneficiaryrepository.save(beneficiary);

		// STEP : 5 Create the Response
		BeneficiaryResponseDTO response = new BeneficiaryResponseDTO();
		response.setBeneficiaryAccountNumber(benefc.getBeneficiaryAccountNumber());
		response.setBankName(benefc.getBankName());
		response.setBeneficiaryname(benefc.getBeneficiaryname());
		response.setCreatedAt(benefc.getCreatedAt());
		response.setIfscode(benefc.getIfscode());
		response.setPhonenumber(benefc.getPhonenumber());
		response.setMessage("Beneficiary is Sucessfully Created");

		return response;
	}

	@Override
	public Beneficiary beneficiaryAccountNumber(Long beneficiaryAccountNumber) {

		Beneficiary beneficiary = beneficiaryrepository.findBybeneficiaryAccountNumber(beneficiaryAccountNumber)
				.orElseThrow(() -> new BeneficiaryAccountNumber(
						" Not valid the BeneficiaryAccountNumber with :" + beneficiaryAccountNumber));
		return beneficiary;
	}

	@Override
	public List<BeneficiaryResponseDTO> findAllBeneficiaries() {

		return beneficiaryrepository.findAll().stream().map(beneficiary -> {

			BeneficiaryResponseDTO dto = new BeneficiaryResponseDTO();
			dto.setBankName(beneficiary.getBankName());
			dto.setBeneficiaryAccountNumber(beneficiary.getBeneficiaryAccountNumber());
			dto.setBeneficiaryname(beneficiary.getBeneficiaryname());
			dto.setCreatedAt(beneficiary.getCreatedAt());
			dto.setIfscode(beneficiary.getIfscode());
			dto.setPhonenumber(beneficiary.getPhonenumber());
			dto.setMessage("Beneficiary Details  fetched successfully  :"+beneficiary);
			return dto;

		})
            .collect(Collectors.toList());

	}

}
