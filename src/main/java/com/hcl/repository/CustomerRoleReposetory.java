package com.hcl.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hcl.entity.CustomerRole;

public interface CustomerRoleReposetory extends JpaRepository<CustomerRole, Long>{

	Optional<CustomerRole> findByRole(String name);

}
