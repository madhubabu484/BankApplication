package com.Bank.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Bank.DTO.UserRequestDto;
import com.Bank.DTO.UserResponseDto;
import com.Bank.Service.UserServiceimpl;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/v1")
public class UserController {

	@Autowired
	private UserServiceimpl userserviceimpl;

	@PostMapping("/createuser")
	public ResponseEntity<UserResponseDto> Creauser(@Valid @RequestBody UserRequestDto request) {
		UserResponseDto response = userserviceimpl.CreateUser(request);
		return ResponseEntity.ok(response);
	}

	@PutMapping("updatebyid/{id}")
	public ResponseEntity<UserResponseDto> updatebyid(@PathVariable("id") Long id, String phonenumber,
			@RequestBody UserRequestDto request) {
		UserResponseDto response = userserviceimpl.updateByid(id, request.getPhonenumber());
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/findallusers")
	public ResponseEntity<List<UserResponseDto>> getAllUsers() {
	    List<UserResponseDto> users = userserviceimpl.findAllUsers();
	    return ResponseEntity.ok(users);
	    }

}