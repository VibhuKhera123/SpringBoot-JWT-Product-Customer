package com.hcl.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hcl.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

	List<Customer> findAllById(Long[] customerId);

    Optional<Customer> findByEmail(String email);

    Optional<Customer> findByPhone(Long phone);

}
