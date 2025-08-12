package com.hcl.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.entity.Category;
import com.hcl.service.CategoryServices;

@RestController
@RequestMapping("/categories")
public class CategoryController {
	
	@Autowired
	private CategoryServices categoryService;

	@PostMapping(value = "/addCategory")
	public ResponseEntity<Category> addNewCategory(@RequestBody Category category){
		
		Category data = categoryService.addCategory(category);
		return ResponseEntity.status(HttpStatus.CREATED).body(data);
	}
	
	@GetMapping(value = "/getAllCategories")
	public ResponseEntity<List<Category>> getAllCategories(){
		return ResponseEntity.status(HttpStatus.OK).body(categoryService.getAllCategories());
	}
	
	@PostMapping(value = "/setProductCategory/{id}")
	public ResponseEntity<Category> addpdtCategory(@PathVariable Long id, List<Long> pids){
		Category category =  categoryService.assignCategoryToProduct(id, pids);
		return ResponseEntity.status(HttpStatus.CREATED).body(category);
	}
	
	
	
}