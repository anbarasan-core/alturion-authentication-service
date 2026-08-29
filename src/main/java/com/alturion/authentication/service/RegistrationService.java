package com.alturion.authentication.service;

import com.alturion.authentication.dto.RegistrationUserRequest;
import com.alturion.authentication.dto.RegistrationUserResponse;
import com.alturion.authentication.entity.User;
import com.alturion.authentication.enums.UserRole;
import com.alturion.authentication.event.UserRegisteredEvent;
import com.alturion.authentication.exception.RegistrationConflictException;
import com.alturion.authentication.kafka.UserRegisteredEventProducer;
import com.alturion.authentication.mapper.RegistrationUserMapper;
import com.alturion.authentication.repository.UserRepository;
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
	private final UserRegisteredEventProducer userRegisteredEventProducer;

	public RegistrationService(UserRepository userRepository, PasswordEncoder passwordEncoder,
			RegistrationUserMapper registrationUserMapper, UserRegisteredEventProducer userRegisteredEventProducer) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.registrationUserMapper = registrationUserMapper;
		this.userRegisteredEventProducer = userRegisteredEventProducer;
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
			UserRegisteredEvent event = new UserRegisteredEvent(savedUser.getUserId(), savedUser.getUsername(),
					savedUser.getFirstName(), savedUser.getLastName(), savedUser.getEmailId());
			userRegisteredEventProducer.publishUserRegisteredEvent(event);
			return registrationUserMapper.toRegistrationUserResponse(savedUser);
		} catch (DataIntegrityViolationException exception) {
			throw new RegistrationConflictException("Username or email already exists.");
		}
	}
}
