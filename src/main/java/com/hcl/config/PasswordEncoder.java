package com.hcl.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.hcl.jwtConfig.JWTAuthenticationFilter;
import com.hcl.jwtConfig.JwtAuthenticationEntryPoint;

@Configuration
public class PasswordEncoder {
	private static final String[] WHITE_LIST_URLS = { "/swagger-ui/**", "/v3/api-docs/**" };
	@Autowired
	private JwtAuthenticationEntryPoint authEntryPoint;
	@Autowired
	private JWTAuthenticationFilter authFilter;

	@Bean
	SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http.csrf(csrf -> csrf.disable()).authorizeHttpRequests((authorize) -> {
			authorize.requestMatchers("/customers/**","/role/**").hasRole("ADMIN");
			authorize.requestMatchers("/swagger-ui/**", "/v3/api-docs/**","/admin/**","/customers/create").permitAll();
			authorize.anyRequest().authenticated();
		}).httpBasic(Customizer.withDefaults());

		http.exceptionHandling(exception -> exception.authenticationEntryPoint(authEntryPoint));
		http.addFilterBefore(authFilter, UsernamePasswordAuthenticationFilter.class);

		return http.build();
	}

	@Bean
	AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
		return configuration.getAuthenticationManager();
	}

	@Bean
	BCryptPasswordEncoder encoder() {
		return new BCryptPasswordEncoder();
	}
//	@Bean
//	UserDetailsService userDetailsService() {
//		UserDetails details = User.builder().username("admin").password(encoder().encode("password")).roles("USER")
//				.build();
//		return new InMemoryUserDetailsManager(details);
//	}

}
