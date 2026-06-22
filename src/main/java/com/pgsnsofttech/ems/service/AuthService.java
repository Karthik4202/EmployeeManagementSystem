package com.pgsnsofttech.ems.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.pgsnsofttech.ems.dto.auth.AuthenticationResponse;
import com.pgsnsofttech.ems.dto.auth.LoginRequest;
import com.pgsnsofttech.ems.dto.auth.RegisterRequest;
import com.pgsnsofttech.ems.exception.UsernameAlreadyExistsException;
import com.pgsnsofttech.ems.model.User;
import com.pgsnsofttech.ems.repository.UserRepository;

@Service
public class AuthService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final AuthenticationManager authenticationManager;
	private final JwtService jwtService;

	public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder,
			AuthenticationManager authenticationManager, JwtService jwtService) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.authenticationManager = authenticationManager;
		this.jwtService = jwtService;
	}

	public String register(RegisterRequest request) {

		if (userRepository.existsByUsername(request.getUsername())) {
			throw new UsernameAlreadyExistsException("Username already exists");
		}

		User user = User.builder().username(request.getUsername())
				.password(passwordEncoder.encode(request.getPassword())).role(request.getRole()).build();

		userRepository.save(user);

		return "User Registration Successfull";
	}

	public AuthenticationResponse login(LoginRequest login) {

	    authenticationManager.authenticate(
	            new UsernamePasswordAuthenticationToken(
	                    login.getUsername(),
	                    login.getPassword()
	            )
	    );

	    String token =
	            jwtService.generateToken(
	                    login.getUsername()
	            );

	    return AuthenticationResponse.builder()
	            .token(token)
	            .build();
	}

}
