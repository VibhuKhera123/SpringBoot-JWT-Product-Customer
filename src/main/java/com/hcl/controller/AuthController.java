package com.hcl.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.dto.JwtAuthResponse;
import com.hcl.dto.LoginDTO;
import com.hcl.service.AuthServices;

@RestController
@RequestMapping("/admin")
public class AuthController {
	@Autowired
	private AuthServices authServices;

	@PostMapping("/login")
	public ResponseEntity<JwtAuthResponse> loginUser(@RequestBody LoginDTO loginDto) {
		System.out.println("generating token");
		System.out.println("Login DTO Data" + loginDto);
		String token = authServices.login(loginDto);
		System.out.println(token);
		JwtAuthResponse jwtAuthResponse = new JwtAuthResponse();
		jwtAuthResponse.setAccessToken(token);
		return new ResponseEntity<>(jwtAuthResponse, HttpStatus.OK);
	}
}
