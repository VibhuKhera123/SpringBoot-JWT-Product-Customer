package com.hcl.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hcl.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {

}
