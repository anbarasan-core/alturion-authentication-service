package authentication_service.service;

import authentication_service.dto.RegistrationUserRequest;
import authentication_service.dto.RegistrationUserResponse;
import authentication_service.entity.User;
import authentication_service.enums.UserRole;
import authentication_service.exception.RegistrationConflictException;
import authentication_service.mapper.RegistrationUserMapper;
import authentication_service.repository.UserRepository;
import java.time.LocalDateTime;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RegistrationService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final RegistrationUserMapper registrationUserMapper;

	public RegistrationService(UserRepository userRepository, PasswordEncoder passwordEncoder,
			RegistrationUserMapper registrationUserMapper) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.registrationUserMapper = registrationUserMapper;
	}

	@Transactional
	public RegistrationUserResponse register(RegistrationUserRequest request) {
		if (userRepository.existsByUsername(request.getUsername())) {
			throw new RegistrationConflictException("Username already exists.");
		}

		if (userRepository.existsByEmailId(request.getEmailId())) {
			throw new RegistrationConflictException("Email already exists.");
		}

		LocalDateTime now = LocalDateTime.now();
		User user = registrationUserMapper.toUser(request);
		user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
		user.setUserRole(UserRole.USER);
		user.setCreatedAt(now);
		user.setUpdatedAt(now);

		try {
			User savedUser = userRepository.saveAndFlush(user);
			return registrationUserMapper.toRegistrationUserResponse(savedUser);
		} catch (DataIntegrityViolationException exception) {
			throw new RegistrationConflictException("Username or email already exists.");
		}
	}
}
