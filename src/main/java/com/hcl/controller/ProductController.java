package com.hcl.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.entity.Product;
import com.hcl.service.ProductServices;

@RestController
@RequestMapping("/products")
public class ProductController {
	@Autowired
	private ProductServices productService;

	@PostMapping("/addProduct")
	public ResponseEntity<Product> saveProduct(@RequestBody Product product) {
		Product saveProduct = productService.saveProduct(product);
		//return ResponseEntity.status(HttpStatus.CREATED).body(saveProduct);
		return new ResponseEntity<>(saveProduct, HttpStatus.CREATED);
	}
	
	
	@PutMapping("/updateDetails/{id}")
	public ResponseEntity<Product> updateProduct(@RequestBody Product product, @PathVariable Long id){
		Product updatePdt = productService.updateProduct(id, product);
		return updatePdt == null ? ResponseEntity.notFound().build() : ResponseEntity.status(HttpStatus.OK).body(updatePdt);
	}
	
	@GetMapping("/all")
	public ResponseEntity<List<Product>> getAllProducts(){
		return ResponseEntity.status(HttpStatus.OK).body(productService.getAllProducts());
	}
	
	@GetMapping("/single/{id}")
	public ResponseEntity<Product> getProductById(@PathVariable Long id){
		return ResponseEntity.status(HttpStatus.OK).body(productService.getProductById(id));
	}
	
	@GetMapping("/byName/{name}")
	public ResponseEntity<List<Product>> getPdtByName(@PathVariable String name){
		return ResponseEntity.status(HttpStatus.OK).body(productService.findProductByName(name));
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity <String> dletePdtById(@PathVariable Long id){
		productService.deleteProduct(id);
		return ResponseEntity.status(HttpStatus.OK).body("Product deleted");
	}
	
	@GetMapping("/byPrice/{price}")
	public ResponseEntity<List<Product>> getPdtByPrice(@PathVariable double price){
		return ResponseEntity.status(HttpStatus.OK).body(productService.findPdtByPrice(price));
	}
	
	@GetMapping("/fullData/{id}")
	public ResponseEntity<Product> getFullPdt(@PathVariable Long id){
		return ResponseEntity.status(HttpStatus.OK).body(productService.getAllProductDetails(id));
	}
}
