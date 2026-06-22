package com.pgsnsofttech.ems.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeDto {

	private Long empId;
	private String empName;
	private String email;
	private BigDecimal salary;
	
	private Long deptId;
	private String deptName;
}
