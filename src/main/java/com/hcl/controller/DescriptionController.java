package com.hcl.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.entity.Description;
import com.hcl.service.DescriptionServices;

@RestController
@RequestMapping(value = "/descriptions")
public class DescriptionController {
	
	@Autowired
	private DescriptionServices descServices;
	
	@PostMapping(value = "/addDescription/{pId}")
	public ResponseEntity<String> createDescription(@PathVariable Long pId, @RequestBody Description descDetails){
		descServices.saveDesc(pId, descDetails);
		return ResponseEntity.status(HttpStatus.CREATED).body("Details added for "+pId+"id");
	}
	
	@GetMapping(value="/getById/{id}")
	public ResponseEntity<Description> getDescriptionById(@PathVariable Long id){
		return ResponseEntity.status(HttpStatus.OK).body(descServices.getDescription(id));
	}
	
	@PutMapping(value = "/updateDescription/{id}")
	public ResponseEntity<String> updateDetails(@PathVariable Long id, @RequestBody Description update){
		Description updatedStatus = descServices.updateDetails(id, update);
		 return updatedStatus == null ? ResponseEntity.notFound().build() : ResponseEntity.ok().body("Description updated");
	}
}
