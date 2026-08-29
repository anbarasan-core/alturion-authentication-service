package com.alturion.authentication.exception;

import com.alturion.authentication.common.ApiResponse;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(RegistrationConflictException.class)
	public ResponseEntity<ApiResponse<Void>> handleRegistrationConflict(RegistrationConflictException exception) {
		return buildResponse(HttpStatus.CONFLICT, exception.getMessage(), null);
	}

	@ExceptionHandler(InvalidCredentialsException.class)
	public ResponseEntity<ApiResponse<Void>> handleInvalidCredentials(InvalidCredentialsException exception) {
		return buildResponse(HttpStatus.UNAUTHORIZED, exception.getMessage(), null);
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiResponse<Map<String, String>>> handleValidationError(
			MethodArgumentNotValidException exception) {
		Map<String, String> errors = new LinkedHashMap<>();
		exception.getBindingResult().getFieldErrors()
				.forEach(error -> errors.putIfAbsent(error.getField(), error.getDefaultMessage()));

		return buildResponse(HttpStatus.BAD_REQUEST, "Validation failed.", errors);
	}

	private <T> ResponseEntity<ApiResponse<T>> buildResponse(HttpStatus status, String message, T data) {
		ApiResponse<T> response = new ApiResponse<>(LocalDateTime.now(), status.value(), message, data);
		return ResponseEntity.status(status).body(response);
	}
}
