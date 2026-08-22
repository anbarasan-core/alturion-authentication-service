package authentication_service.controller;

import authentication_service.common.ApiResponse;
import authentication_service.dto.LoginRequest;
import authentication_service.dto.LoginResponse;
import authentication_service.dto.RegistrationUserRequest;
import authentication_service.dto.RegistrationUserResponse;
import authentication_service.service.LoginService;
import authentication_service.service.RegistrationService;
import jakarta.validation.Valid;
import java.time.LocalDateTime;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthenticationController {

	private final RegistrationService registrationService;
	private final LoginService loginService;

	public AuthenticationController(RegistrationService registrationService, LoginService loginService) {
		this.registrationService = registrationService;
		this.loginService = loginService;
	}

	@PostMapping("/register")
	public ResponseEntity<ApiResponse<RegistrationUserResponse>> userRegistration(
			@Valid @RequestBody RegistrationUserRequest request) {
		RegistrationUserResponse registrationResponse = registrationService.register(request);
		ApiResponse<RegistrationUserResponse> response = new ApiResponse<>(
				LocalDateTime.now(),
				HttpStatus.CREATED.value(),
				"User registered successfully",
				registrationResponse);

		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@PostMapping("/login")
	public ResponseEntity<ApiResponse<LoginResponse>> userLogin(@Valid @RequestBody LoginRequest request) {
		LoginResponse loginResponse = loginService.login(request);
		ApiResponse<LoginResponse> response = new ApiResponse<>(
				LocalDateTime.now(),
				HttpStatus.OK.value(),
				"Login successful",
				loginResponse);

		return ResponseEntity.ok(response);
	}
}
