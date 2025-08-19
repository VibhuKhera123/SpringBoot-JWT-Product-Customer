package com.hcl.dto;

import java.util.Set;

import com.hcl.entity.Product;

public class CustomerDTO {

	private String customerName;
	private String customerEmailAddress;
	private Long customerPhoneNumber;
	private String password;
	private Set<Product> customerProduct;

	public CustomerDTO() {
	}
	
	
	
	public String getPassword() {
		return password;
	}



	public void setPassword(String password) {
		this.password = password;
	}



	public Set<Product> getCustomerProduct() {
		return customerProduct;
	}

	public void setCustomerProduct(Set<Product> customerProduct) {
		this.customerProduct = customerProduct;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getCustomerEmailAddress() {
		return customerEmailAddress;
	}

	public void setCustomerEmailAddress(String customerEmailAddress) {
		this.customerEmailAddress = customerEmailAddress;
	}

	public Long getCustomerPhoneNumber() {
		return customerPhoneNumber;
	}

	public void setCustomerPhoneNumber(Long customerPhoneNumber) {
		this.customerPhoneNumber = customerPhoneNumber;
	}

}
