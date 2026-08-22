package authentication_service.mapper;

import authentication_service.enums.UserRole;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;

@Component
public class UserRoleAuthorityMapper {

	private static final String ROLE_PREFIX = "ROLE_";

	public GrantedAuthority toGrantedAuthority(UserRole userRole) {
		return new SimpleGrantedAuthority(ROLE_PREFIX + userRole.name());
	}
}
