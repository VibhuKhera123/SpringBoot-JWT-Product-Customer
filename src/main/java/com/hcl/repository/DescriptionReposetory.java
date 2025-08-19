package com.hcl.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hcl.entity.Description;

public interface DescriptionReposetory extends JpaRepository<Description, Long>{

}
