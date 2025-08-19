package com.hcl.service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.hcl.dto.CustomerDTO;
import com.hcl.entity.Customer;
import com.hcl.entity.Product;
import com.hcl.exception.CustomerNotFoundException;
import com.hcl.exception.EmailAlreadyInUseException;
import com.hcl.exception.PhoneNumberAlreadyInUseException;
import com.hcl.jwtConfig.JwtTokenProvider;
import com.hcl.mapper.CustomerMapper.CustomerMapper;
import com.hcl.repository.CustomerRepository;
import com.hcl.repository.ProductRepository;

@Service
public class CustomerService {

	@Autowired
	private CustomerRepository customerRepository;

	@Autowired
	private ProductRepository pdtRepo;

	@Autowired
	private CustomerMapper customerMapper;
	
	@Autowired
	private JwtTokenProvider jwtTokenProvider;
	
	@Autowired
	private BCryptPasswordEncoder passwordEncoder;

	public String createNewCustomer(Customer customer) {
		Customer foundEmail = customerRepository.findByEmail(customer.getEmail()).orElse(null);
		Customer foundPhone = customerRepository.findByPhone(customer.getPhone()).orElse(null);
		if (foundEmail != null) {
			throw new EmailAlreadyInUseException("Email entered already in use! please add another email.");
		} else if (foundPhone != null) {
			throw new PhoneNumberAlreadyInUseException(
					"Phone Number already in use! please enter another phone number.");
		}
		String encodedPassword = passwordEncoder.encode(customer.getPassKey());
		customer.setPassKey(encodedPassword);
		Customer data = customerRepository.save(customer);
		var auth = new UsernamePasswordAuthenticationToken(data.getEmail(), null);
		String token = jwtTokenProvider.generateJwtToken(auth);
		return token;
	}

	public List<Customer> getAllCustomer() {
		return customerRepository.findAll();
	}

	public CustomerDTO getCustomerbyId(Long id) {
		Customer customer = customerRepository.findById(id)
				.orElseThrow(() -> new CustomerNotFoundException("No customer with " + id + " available"));
		return customerMapper.toDto(customer);
	}

	public void deleteCustomer(Long id) {
		Customer found = customerRepository.findById(id).orElse(null);
		if (found != null) {
			customerRepository.deleteById(id);
		}
	}

	public void assignCustomerToProduct(List<Long> customerId, List<Long> productId) {
		List<Customer> foundAll = customerRepository.findAllById(customerId);
		List<Product> product = pdtRepo.findAllById(productId);
		if (!foundAll.isEmpty() && !product.isEmpty()) {
			for (Customer c : foundAll) {
				for (Product p : product) {
					if (!c.getProduct().contains(p)) {
						c.getProduct().add(p);
					}

					if (!p.getCustomer().contains(c)) {
						p.getCustomer().add(c);
					}
				}
			}
		}

		customerRepository.saveAll(foundAll);
	}



}
