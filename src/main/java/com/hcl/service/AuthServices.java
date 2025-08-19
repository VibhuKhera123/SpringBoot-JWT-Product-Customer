package com.hcl.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.hcl.config.PasswordEncoder;
import com.hcl.dto.LoginDTO;
import com.hcl.entity.Customer;
import com.hcl.jwtConfig.JwtTokenProvider;

@Service
public class AuthServices {

	@Autowired
	private LoadUserService services;

	@Autowired
	private JwtTokenProvider jwtTokenProvider;

	@Autowired
	private BCryptPasswordEncoder passwordEncoder;

	public String login(LoginDTO loginDto) {
//		Authentication auth = authManager
//				.authenticate(new UsernamePasswordAuthenticationToken(loginDto.getEmail(), loginDto.getPassword()));
		System.out.println(loginDto.getEmail());
		Customer customer = services.getCustomerByEmail(loginDto.getEmail());
		if (passwordEncoder.matches(loginDto.getPassword(), customer.getPassKey())) {
			Authentication auth = new UsernamePasswordAuthenticationToken(customer.getEmail(), null);
			String token = jwtTokenProvider.generateJwtToken(auth);

			return token;
		}

		return "Invalid Credentials";

	}
}
