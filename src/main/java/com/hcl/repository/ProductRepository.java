package com.hcl.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.hcl.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
	@Query("SELECT p from Product p where p.name = :name")
	List<Product> findByName(@Param("name") String name);

	List<Product> findByPrice(@Param("price") double price);
}
