package com.alturion.authentication.security;

import com.alturion.authentication.enums.UserRole;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import java.time.Instant;
import java.util.Date;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class JwtService {

	private final SecretKey signingKey;
	private final long expirationMilliseconds;

	public JwtService(@Value("${jwt.secret}") String secret,
			@Value("${jwt.expiration-ms}") long expirationMilliseconds) {
		this.signingKey = Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));
		this.expirationMilliseconds = expirationMilliseconds;
	}

	public String generateToken(String username, UserRole userRole) {
		Instant issuedAt = Instant.now();
		Instant expiration = issuedAt.plusMillis(expirationMilliseconds);

		return Jwts.builder()
				.subject(username)
				.claim("role", userRole.name())
				.issuedAt(Date.from(issuedAt))
				.expiration(Date.from(expiration))
				.signWith(signingKey)
				.compact();
	}

	public JwtAuthenticationDetails parseAndValidate(String token) {
		Claims claims = Jwts.parser()
				.verifyWith(signingKey)
				.build()
				.parseSignedClaims(token)
				.getPayload();

		String username = claims.getSubject();
		String role = claims.get("role", String.class);
		if (username == null || username.isBlank() || role == null || role.isBlank()) {
			throw new MalformedJwtException("JWT is missing required authentication claims.");
		}

		return new JwtAuthenticationDetails(username, UserRole.valueOf(role));
	}

	public record JwtAuthenticationDetails(String username, UserRole userRole) {
	}
}
