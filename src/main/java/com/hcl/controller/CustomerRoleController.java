package com.hcl.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.entity.CustomerRole;
import com.hcl.service.CustomerRoleServices;

@RestController
@RequestMapping("/roles")
public class CustomerRoleController {
	@Autowired
	private CustomerRoleServices roleServices;

	@PostMapping("/addNewRole")
	public ResponseEntity<String> addNewRole(@RequestBody CustomerRole role) {
		roleServices.createNewRole(role);
		return ResponseEntity.status(HttpStatus.CREATED).body("Role Added");
	}

}
