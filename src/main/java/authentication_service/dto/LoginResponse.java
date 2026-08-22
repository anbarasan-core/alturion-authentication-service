package authentication_service.dto;

import authentication_service.enums.UserRole;

public class LoginResponse {

	private String token;
	private String tokenType;
	private UserRole userRole;

	public LoginResponse() {
	}

	public LoginResponse(String token, String tokenType, UserRole userRole) {
		this.token = token;
		this.tokenType = tokenType;
		this.userRole = userRole;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public String getTokenType() {
		return tokenType;
	}

	public void setTokenType(String tokenType) {
		this.tokenType = tokenType;
	}

	public UserRole getUserRole() {
		return userRole;
	}

	public void setUserRole(UserRole userRole) {
		this.userRole = userRole;
	}
}
