package com.Bank.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Bank.Model.User;
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
	
	
	Optional<User> findByidOrPhonenumber(Long user_id, String phonenumber);
	Optional<User> findByid(Long id);


}
