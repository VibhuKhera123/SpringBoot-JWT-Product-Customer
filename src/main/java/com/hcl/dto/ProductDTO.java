package com.hcl.dto;

import java.util.Locale.Category;
import java.util.Set;

public class ProductDTO {
    private String productName;
    private double productPrice;
    private Category productCategory;
    private Set<CustomerDTO> productCustomer;

    public String getProductName() {
        return productName;
    }

    public double getProductPrice() {
        return productPrice;
    }

    public Category getProductCategory() {
        return productCategory;
    }

    public Set<CustomerDTO> getProductCustomer() {
        return productCustomer;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setProductPrice(double productPrice) {
        this.productPrice = productPrice;
    }

    public void setProductCategory(Category productCategory) {
        this.productCategory = productCategory;
    }

    public void setProductCustomer(Set<CustomerDTO> productCustomer) {
        this.productCustomer = productCustomer;
    }

}
