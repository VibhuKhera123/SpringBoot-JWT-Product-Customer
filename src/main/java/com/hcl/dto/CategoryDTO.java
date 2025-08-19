package com.hcl.dto;

import java.util.List;

public class CategoryDTO {
    private String categoryName;
    private List<ProductDTO> productDTOList;

    public String getCategoryName() {
        return categoryName;
    }

    public List<ProductDTO> getProductDTOList() {
        return productDTOList;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public void setProductDTOList(List<ProductDTO> productDTOList) {
        this.productDTOList = productDTOList;
    }
}
