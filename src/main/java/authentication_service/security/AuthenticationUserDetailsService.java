package authentication_service.security;

import authentication_service.entity.User;
import authentication_service.mapper.UserRoleAuthorityMapper;
import authentication_service.repository.UserRepository;
import java.util.List;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationUserDetailsService implements UserDetailsService {

	private final UserRepository userRepository;
	private final UserRoleAuthorityMapper userRoleAuthorityMapper;

	public AuthenticationUserDetailsService(UserRepository userRepository, UserRoleAuthorityMapper userRoleAuthorityMapper) {
		this.userRepository = userRepository;
		this.userRoleAuthorityMapper = userRoleAuthorityMapper;
	}

	@Override
	public UserDetails loadUserByUsername(String username) {
		User user = userRepository.findByUsername(username)
				.orElseThrow(() -> new UsernameNotFoundException("Invalid username or password."));

		return new AuthenticatedUserDetails(
				user.getUsername(),
				user.getPasswordHash(),
				user.getUserRole(),
				List.of(userRoleAuthorityMapper.toGrantedAuthority(user.getUserRole())));
	}
}
