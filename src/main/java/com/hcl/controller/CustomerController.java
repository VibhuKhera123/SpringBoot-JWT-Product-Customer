package com.hcl.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.dto.CustomerDTO;
import com.hcl.dto.JwtAuthResponse;
import com.hcl.entity.Customer;
import com.hcl.service.CustomerService;

@RestController
@RequestMapping("/customers")
public class CustomerController {
	@Autowired
	private CustomerService services;
	
	@PostMapping(value = "/create")
	public ResponseEntity<JwtAuthResponse> addNewCustomer(@RequestBody Customer data) {
		String token = services.createNewCustomer(data);
		JwtAuthResponse response = new JwtAuthResponse();
		response.setAccessToken(token);
		return new ResponseEntity<>(response,HttpStatus.CREATED);
	}
	
	@PutMapping("/assignProduct")
	public ResponseEntity<String> assignProducts(@RequestParam List<Long> customerId, @RequestParam List<Long> productId){
		services.assignCustomerToProduct(customerId, productId);
		return ResponseEntity.ok().body("Products Updated");
	}
	
	@GetMapping("/allCustomers")
	public ResponseEntity<List<Customer>> getAllCustomers(){
		return ResponseEntity.status(HttpStatus.OK).body(services.getAllCustomer());
	}
	
	@GetMapping("/single/{customerId}")
	public ResponseEntity<CustomerDTO> findSingleCustomer(@PathVariable Long customerId){
		return ResponseEntity.ok().body(services.getCustomerbyId(customerId));
	}
} 
