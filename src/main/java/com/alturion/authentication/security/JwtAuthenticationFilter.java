package com.alturion.authentication.security;

import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.alturion.authentication.mapper.UserRoleAuthorityMapper;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

	private static final String BEARER_PREFIX = "Bearer ";

	private final JwtService jwtService;
	private final CustomAuthenticationEntryPoint authenticationEntryPoint;
	private final UserRoleAuthorityMapper userRoleAuthorityMapper;

	public JwtAuthenticationFilter(JwtService jwtService, CustomAuthenticationEntryPoint authenticationEntryPoint,
			UserRoleAuthorityMapper userRoleAuthorityMapper) {
		this.jwtService = jwtService;
		this.authenticationEntryPoint = authenticationEntryPoint;
		this.userRoleAuthorityMapper = userRoleAuthorityMapper;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
			FilterChain filterChain) throws ServletException, IOException {
		String authorizationHeader = request.getHeader(HttpHeaders.AUTHORIZATION);
		if (authorizationHeader == null || !authorizationHeader.startsWith(BEARER_PREFIX)) {
			filterChain.doFilter(request, response);
			return;
		}

		String token = authorizationHeader.substring(BEARER_PREFIX.length());
		try {
			JwtService.JwtAuthenticationDetails authenticationDetails = jwtService.parseAndValidate(token);
			if (SecurityContextHolder.getContext().getAuthentication() == null) {
				UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
						authenticationDetails.username(),
						null,
						List.of(userRoleAuthorityMapper.toGrantedAuthority(authenticationDetails.userRole())));
				authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

				SecurityContext securityContext = SecurityContextHolder.createEmptyContext();
				securityContext.setAuthentication(authentication);
				SecurityContextHolder.setContext(securityContext);
			}

			filterChain.doFilter(request, response);
		} catch (JwtException | IllegalArgumentException exception) {
			SecurityContextHolder.clearContext();
			authenticationEntryPoint.commence(request, response,
					new BadCredentialsException("Invalid or expired token.", exception));
		}
	}
}
