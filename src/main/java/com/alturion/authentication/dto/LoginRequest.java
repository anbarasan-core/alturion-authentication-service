package com.alturion.authentication.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class LoginRequest {

	@NotBlank(message = "Username is required.")
	@Size(min = 8, max = 15, message = "Username must be between 8 and 15 characters.")
	@Pattern(regexp = "^[a-z0-9@_]+$", message = "Username contains only lowercase letters, digits, @, and _.")
	private String username;

	@NotBlank(message = "Password is required.")
	private String password;

	public LoginRequest() {
	}

	public LoginRequest(String username, String password) {
		this.username = username;
		this.password = password;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
}
