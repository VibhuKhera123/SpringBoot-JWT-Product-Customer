package com.hcl.jwtConfig;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;
import java.security.Key;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtTokenProvider {
	@Value("4J4eiSIDjB6QNFpuDiwmjoo/9hUN8w/n1tMbixGGOqQ=")
	private String jwtSecret;
	@Value("604800000")
	private long jwtExpirationDate;

	public String generateJwtToken(Authentication authentication) {
		String username = authentication.getName();
		Date currentDate = new Date();
		Date expiryDate = new Date(currentDate.getTime() + jwtExpirationDate);
		String token = Jwts.builder().subject(username).issuedAt(new Date()).expiration(expiryDate).signWith(key())
				.compact();

		return token;
	}

	private Key key() {
		return Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtSecret));
	}

	public String getUserName(String token) {
		return Jwts.parser().verifyWith((SecretKey) key()).build().parseSignedClaims(token).getPayload().getSubject();
	}
	
	public boolean validateToken(String token) {
		Jwts.parser().verifyWith((SecretKey) key()).build().parse(token);
		return true;
	}
}
