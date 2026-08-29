package com.alturion.authentication.mapper;

import com.alturion.authentication.dto.RegistrationUserRequest;
import com.alturion.authentication.dto.RegistrationUserResponse;
import com.alturion.authentication.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RegistrationUserMapper {

	@Mapping(target = "userId", ignore = true)
	@Mapping(target = "passwordHash", ignore = true)
	@Mapping(target = "userRole", ignore = true)
	@Mapping(target = "createdAt", ignore = true)
	@Mapping(target = "updatedAt", ignore = true)
	User toUser(RegistrationUserRequest request);

	RegistrationUserResponse toRegistrationUserResponse(User user);
}
