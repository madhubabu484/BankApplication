package com.Bank.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.Bank.DTO.UserRequestDto;
import com.Bank.DTO.UserResponseDto;

@Service
public interface UserService {
	
	
	UserResponseDto CreateUser(UserRequestDto request);
	UserResponseDto updateByid(Long id , String phonenumber );
	List<UserResponseDto> findAllUsers();

}

