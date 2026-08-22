package authentication_service.exception;

public class RegistrationConflictException extends RuntimeException {

	public RegistrationConflictException(String message) {
		super(message);
	}
}
