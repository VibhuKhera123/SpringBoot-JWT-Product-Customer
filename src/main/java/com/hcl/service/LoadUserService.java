package com.hcl.service;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.hcl.entity.Customer;
import com.hcl.exception.CustomerNotFoundException;
import com.hcl.repository.CustomerRepository;

@Service
public class LoadUserService {
	@Autowired
	private CustomerRepository customerRepository;

	public Customer getCustomerByEmail(String email) throws UsernameNotFoundException {
		System.out.println(email);
		Customer customer = customerRepository.findByEmail(email)
				.orElseThrow(() -> new CustomerNotFoundException("No customer with this email"));
//		Set<GrantedAuthority> authorities = customer.getRoles().stream()
//				.map((role) -> new SimpleGrantedAuthority(role.getRole())).collect(Collectors.toSet());
		return customer;
	}
}
