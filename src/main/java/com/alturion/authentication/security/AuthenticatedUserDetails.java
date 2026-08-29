package com.alturion.authentication.security;

import com.alturion.authentication.enums.UserRole;
import java.util.Collection;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

public class AuthenticatedUserDetails implements UserDetails {

	private final String username;
	private final String passwordHash;
	private final UserRole userRole;
	private final Collection<? extends GrantedAuthority> authorities;

	public AuthenticatedUserDetails(String username, String passwordHash, UserRole userRole,
			Collection<? extends GrantedAuthority> authorities) {
		this.username = username;
		this.passwordHash = passwordHash;
		this.userRole = userRole;
		this.authorities = authorities;
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return authorities;
	}

	@Override
	public String getPassword() {
		return passwordHash;
	}

	@Override
	public String getUsername() {
		return username;
	}

	public UserRole getUserRole() {
		return userRole;
	}
}
