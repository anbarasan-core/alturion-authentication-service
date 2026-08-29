package com.alturion.authentication.service;

import com.alturion.authentication.dto.LoginRequest;
import com.alturion.authentication.dto.LoginResponse;
import com.alturion.authentication.enums.UserRole;
import com.alturion.authentication.exception.InvalidCredentialsException;
import com.alturion.authentication.security.AuthenticatedUserDetails;
import com.alturion.authentication.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;

@Service
public class LoginService {

	private final AuthenticationManager authenticationManager;
	private final JwtService jwtService;

	public LoginService(AuthenticationManager authenticationManager, JwtService jwtService) {
		this.authenticationManager = authenticationManager;
		this.jwtService = jwtService;
	}

	public LoginResponse login(LoginRequest request) {
		try {
			Authentication authentication = authenticationManager.authenticate(
					UsernamePasswordAuthenticationToken.unauthenticated(request.getUsername(), request.getPassword()));
			UserRole userRole = extractUserRole(authentication);
			String token = jwtService.generateToken(authentication.getName(), userRole);

			return new LoginResponse(token, "Bearer", userRole);
		} catch (AuthenticationException exception) {
			throw new InvalidCredentialsException();
		}
	}

	private UserRole extractUserRole(Authentication authentication) {
		if (authentication.getPrincipal() instanceof AuthenticatedUserDetails userDetails) {
			return userDetails.getUserRole();
		}

		throw new InvalidCredentialsException();
	}
}
