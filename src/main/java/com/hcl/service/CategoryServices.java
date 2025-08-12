package com.hcl.service;

import java.util.List;
import com.hcl.entity.Category;
import com.hcl.entity.Product;
import com.hcl.repository.CategoryRepository;
import com.hcl.repository.ProductRepository;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

@Service
public class CategoryServices {
	@Autowired
	private CategoryRepository categoryRepo;

	@Autowired
	private ProductRepository productRepo;

	public Category addCategory(Category category) {

		return categoryRepo.save(category);
	}

	public List<Category> getAllCategories() {
		return categoryRepo.findAll();
	}

	public Category updateCategory(Long id, Category categoryDetails) {
		Category foundCategory = categoryRepo.findById(id).orElse(null);
		if (foundCategory != null) {
			foundCategory.setName(categoryDetails.getName());
			return categoryRepo.save(foundCategory);
		} else {
			return null;
		}
	}

	public Category assignCategoryToProduct(Long categoryId, List<Long> productId) {
		Category category = categoryRepo.findById(categoryId).orElse(null);
		if (category != null) {
			List<Product> pdts = productRepo.findAllById(productId);
			for (Product p : pdts) {
				p.setCategory(category);
			}
			productRepo.saveAll(pdts);
			//category.setProducts(pdts);
			return categoryRepo.save(category);
		} else {
			return null;
		}
	}

	public void deleteCategory(Long id) {
		categoryRepo.deleteById(id);
	}

}
