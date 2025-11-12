package com.Bank.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Bank.DTO.AccountRequestDto;
import com.Bank.DTO.AccountResponseDto;
import com.Bank.DTO.BeneficiaryRequestDTO;
import com.Bank.DTO.BeneficiaryResponseDTO;
import com.Bank.DTO.UserRequestDto;
import com.Bank.DTO.UserResponseDto;
import com.Bank.Model.Account;
import com.Bank.Model.Beneficiary;
import com.Bank.Model.User;
import com.Bank.Repository.AccountRepository;
import com.Bank.Repository.BeneficiaryRepository;
import com.Bank.Repository.UserRepository;

@Service
public class UserServiceimpl implements UserService {

	@Autowired
	private UserRepository userrepository;

	@Autowired
	private AccountRepository accountrepository;

	@Autowired
	private BeneficiaryRepository beneficiaryrepository;

	@Override
	public UserResponseDto CreateUser(UserRequestDto request) {

		User user = new User();
		user.setName(request.getName());
		user.setEmail(request.getEmail());
		user.setPassword(request.getPassword());
		user.setPhonenumber(request.getPhonenumber());
		user.setAge(request.getAge());
		User savedUser = userrepository.save(user);

		AccountRequestDto accountDto = request.getAccountdetails();

		BeneficiaryRequestDTO beneficiarydto = request.getBeneficiarydetails();

		AccountResponseDto accountResponse = null;

		if (accountDto != null) {
			Account account = new Account();
			account.setBalance(accountDto.getBalance());
			account.setBankname(accountDto.getBankname());
			account.setIfscode(accountDto.getIfscode());
			account.setAccountstatus(accountDto.getAccountstatus());
			account.setAccounttype(accountDto.getAccounttype());
			account.setAccountdescription(accountDto.getAccountdescription());
			account.setUser(savedUser);

			Account savedAccount = accountrepository.save(account);

			accountResponse = new AccountResponseDto();
			accountResponse.setAccountdescription(savedAccount.getAccountdescription());
			accountResponse.setAccountNumber(savedAccount.getAccountNumber());
			accountResponse.setBankname(savedAccount.getBankname());
			accountResponse.setMessage("Account created successfully");
		}

		Beneficiary benificary = new Beneficiary();

		benificary.setBeneficiaryAccountNumber(beneficiarydto.getBeneficiaryAccountNumber());
		benificary.setBeneficiaryname(beneficiarydto.getBeneficiaryname());
		benificary.setBankName(beneficiarydto.getBankName());
		benificary.setCreatedAt(beneficiarydto.getCreatedAt());
		benificary.setIfscode(beneficiarydto.getIfscode());
		benificary.setPhonenumber(beneficiarydto.getPhonenumber());
		benificary.setUser(savedUser);

		Beneficiary savebeneficiary = beneficiaryrepository.save(benificary);

		BeneficiaryResponseDTO dtoresponse = new BeneficiaryResponseDTO();

		dtoresponse.setBeneficiaryAccountNumber(savebeneficiary.getBeneficiaryAccountNumber());
		dtoresponse.setBeneficiaryname(savebeneficiary.getBeneficiaryname());
		dtoresponse.setCreatedAt(savebeneficiary.getCreatedAt());
		dtoresponse.setIfscode(savebeneficiary.getIfscode());
		dtoresponse.setPhonenumber(savebeneficiary.getPhonenumber());
		dtoresponse.setMessage("Sucefuuly Created the Beneficiary Details");

		UserResponseDto response = new UserResponseDto();
		response.setMessage("User and account created successfully");
		response.setAccountdetails(accountResponse);
		response.setAge(request.getAge());
		response.setEmail(request.getEmail());
		response.setName(request.getName());
		response.setPhonenumber(request.getPhonenumber());
		response.setBeneficiary(dtoresponse);

		return response;

	}

	@Override
	public UserResponseDto updateByid(Long id, String phonenumber) {

		User updateuser = userrepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Cannot find the ID :" + id));

		updateuser.setPhonenumber(phonenumber);
		updateuser.setUpdatedAt(LocalDateTime.now());
		User user = userrepository.save(updateuser);

		UserResponseDto response = new UserResponseDto();
		response.setMessage("Phone number updated successfully to: " + phonenumber);
		return response;
	}

	@Override
	public List<UserResponseDto> findAllUsers() {

		 return userrepository.findAll()
		            .stream()
		            .map(user -> {
		                UserResponseDto dto = new UserResponseDto();
		                dto.setName(user.getName());
		                dto.setEmail(user.getEmail());
		                dto.setAge(user.getAge());
		                dto.setPhonenumber(user.getPhonenumber());

		                
		                return dto;
		            })
		            .collect(Collectors.toList());
		}
}