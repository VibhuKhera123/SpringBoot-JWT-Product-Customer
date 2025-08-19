package com.hcl.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hcl.entity.CustomerRole;
import com.hcl.repository.CustomerRoleReposetory;

@Service
public class CustomerRoleServices {
	@Autowired
	private CustomerRoleReposetory roleReposetory;

	public CustomerRole getRoleByName(String name) {
		CustomerRole role = roleReposetory.findByRole(name).orElse(null);
		return role;
	}
	
	public CustomerRole createNewRole(CustomerRole role) {
		CustomerRole role1 = roleReposetory.save(role);
		return role1;
	}
	
}
