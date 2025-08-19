package com.hcl.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hcl.entity.Description;
import com.hcl.entity.Product;
import com.hcl.repository.DescriptionReposetory;
import com.hcl.repository.ProductRepository;

@Service
public class DescriptionServices {
	@Autowired
	private DescriptionReposetory descRepo;

	@Autowired
	private ProductRepository pdtRepo;

	public Description saveDesc(Long pdtId, Description desc) {
		Product foundPdt = pdtRepo.findById(pdtId).orElse(null);
		if (foundPdt != null) {
			desc.setProduct(foundPdt);
			return descRepo.save(desc);
		} else {
			return null;
		}
	}
	
	public Description updateDetails(Long id, Description update) {
		Description desc = descRepo.findById(id).orElse(null);
		if(desc == null) {
			return null;
		}else {
			desc.setDetail(update.getDetail());
			desc.setWarrentyInYear(update.getWarrentyInYear());
			descRepo.save(desc);
			return desc;
		}
	}

	public Description getDescription(Long id) {
		return descRepo.findById(id).orElse(null);
	}

}
