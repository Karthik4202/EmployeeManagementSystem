package com.pgsnsofttech.ems.dto.auth;

import com.pgsnsofttech.ems.enums.Role;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {

	@NotBlank
	private String username;
	
	@NotBlank
	private String password;
	
	private Role role;
}
