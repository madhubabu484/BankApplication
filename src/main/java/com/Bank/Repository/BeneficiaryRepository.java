package com.Bank.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Bank.Model.Beneficiary;
import com.Bank.Model.User;

@Repository
public interface BeneficiaryRepository extends JpaRepository<Beneficiary, Long> {
    boolean existsByUserAndBeneficiaryAccountNumber(User user, Long beneficiaryAccountNumber);
    
    Optional<Beneficiary> findBybeneficiaryAccountNumber(Long beneficiaryAccountNumber);

}
