package com.pgsnsofttech.ems.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateEmployeeRequest {

	@NotBlank
	@Size(min = 3, max = 50)
	private String empName;
	
	@NotBlank
	@Email
	private String email;
	
	@NotNull
	@Positive
	private BigDecimal salary;
	
	@NotNull
	private LocalDate joiningDate;
	
	@NotNull
	@Positive
	private Long deptId;
}
