package com.alturion.authentication.dto;

import com.alturion.authentication.enums.UserRole;

public class RegistrationUserResponse {

	private Long userId;
	private String username;
	private String firstName;
	private String lastName;
	private String emailId;
	private UserRole userRole;
	private String phoneNumber;
	private String countryCode;

	public RegistrationUserResponse() {
	}

	public RegistrationUserResponse(Long userId, String username, String firstName, String lastName,
			String emailId, UserRole userRole, String phoneNumber, String countryCode) {
		this.userId = userId;
		this.username = username;
		this.firstName = firstName;
		this.lastName = lastName;
		this.emailId = emailId;
		this.userRole = userRole;
		this.phoneNumber = phoneNumber;
		this.countryCode = countryCode;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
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

	public UserRole getUserRole() {
		return userRole;
	}

	public void setUserRole(UserRole userRole) {
		this.userRole = userRole;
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
