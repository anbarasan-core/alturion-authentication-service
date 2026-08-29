package com.alturion.authentication.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class RegistrationUserRequest {

	@NotBlank(message = "Username is required.")
	@Size(min = 8, max = 15, message = "Username must be between 8 and 15 characters.")
	@Pattern(regexp = "^[a-z0-9@_]+$", message = "Username must contain only lowercase letters, digits, @, and _.")
	private String username;

	@NotBlank(message = "First name is required.")
	@Pattern(regexp = "^[A-Za-z]+$", message = "First name must contain only alphabetic characters.")
	private String firstName;

	@NotBlank(message = "Last name is required.")
	@Pattern(regexp = "^[A-Za-z]+$", message = "Last name must contain only alphabetic characters.")
	private String lastName;

	@NotBlank(message = "Email ID is required.")
	@Email(message = "Email ID must be a valid email address.")
	private String emailId;

	@NotBlank(message = "Password is required.")
	@Size(min = 8, message = "Password must be at least 8 characters.")
	@Pattern(regexp = "(?s)^(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z0-9]).+$", message = "Password must contain at least one uppercase letter, one digit, and one special character.")
	private String password;

	@NotBlank(message = "Phone number is required.")
	@Pattern(regexp = "^\\d{10}$", message = "Phone number must contain exactly 10 numeric digits.")
	private String phoneNumber;

	@NotBlank(message = "Country code is required.")
	@Pattern(regexp = "^\\+\\d+$", message = "Country code must start with + and contain digits only.")
	private String countryCode;

	public RegistrationUserRequest() {
	}

	public RegistrationUserRequest(String username, String firstName, String lastName, String emailId,
			String password, String phoneNumber, String countryCode) {
		this.username = username;
		this.firstName = firstName;
		this.lastName = lastName;
		this.emailId = emailId;
		this.password = password;
		this.phoneNumber = phoneNumber;
		this.countryCode = countryCode;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getCountryCode() {
		return countryCode;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}
}
