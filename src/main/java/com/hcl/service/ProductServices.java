package com.hcl.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hcl.entity.Product;
import com.hcl.repository.ProductRepository;

@Service
public class ProductServices {
	@Autowired
	private ProductRepository productRepo;

	public Product saveProduct(Product product) {
		return productRepo.save(product);
	}

	public void deleteProduct(Long id) {
		productRepo.deleteById(id);
	}

	public Product updateProduct(Long id, Product product) {
		Product pdt = productRepo.findById(id).orElse(null);
		if (pdt != null) {
			pdt.setName(product.getName());
			pdt.setPrice(product.getPrice());
			return productRepo.save(pdt);
		} else {
			return null;
		}
	}

	public Product getProductById(Long id) {
		return productRepo.findById(id).orElse(null);
	}

	public List<Product> getAllProducts() {
		return productRepo.findAll();
	}
	
	public List<Product> findProductByName(String name){
		return productRepo.findByName(name);
	}
	
	public List<Product> findPdtByPrice(double price){
		return productRepo.findByPrice(price);
	}
	
	public Product getAllProductDetails(Long id) {
		return productRepo.findFullProductById(id);
	}
}
