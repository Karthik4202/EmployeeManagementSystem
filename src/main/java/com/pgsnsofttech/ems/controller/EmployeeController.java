package com.pgsnsofttech.ems.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pgsnsofttech.ems.dto.ApiResponse;
import com.pgsnsofttech.ems.dto.CreateEmployeeRequest;
import com.pgsnsofttech.ems.dto.EmployeeDto;
import com.pgsnsofttech.ems.service.EmployeeService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;

@Tag(name = "Employee APIs", description = "Operations related to employees")
@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

	private final EmployeeService employeeService;

	public EmployeeController(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}

	@Operation(summary = "Get all employees")
	@GetMapping
	@PreAuthorize("hasAnyRole('ADMIN','USER')")
	public ResponseEntity<ApiResponse<Page<EmployeeDto>>> getAllEmployees(Pageable pageable) {
		Page<EmployeeDto> employeeDtosPage = employeeService.getAllEmployees(pageable);

		return ResponseEntity.ok(
				ApiResponse.<Page<EmployeeDto>>builder()
				.success(true)
				.message("Employees Fetched Successfully")
				.data(employeeDtosPage)
				.build());
	}

	@Operation(summary = "Get employee by ID")
	@GetMapping("/{id}")
	@PreAuthorize("hasAnyRole('ADMIN','USER')")
	public ResponseEntity<ApiResponse<EmployeeDto>> getEmployeeById(@PathVariable @Positive Long id) {
		EmployeeDto employeeDto = employeeService.getEmployeeById(id);

		return ResponseEntity.ok(
				ApiResponse.<EmployeeDto>builder()
				.success(true)
				.message("Employee Fetched Successfully")
				.data(employeeDto)
				.build());
	}

	@Operation(summary = "Create Employee")
	@PostMapping
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<ApiResponse<EmployeeDto>> createEmployee(
			@Valid @RequestBody CreateEmployeeRequest createEmployeeRequest) {

		EmployeeDto employeeDto = employeeService.createEmployee(createEmployeeRequest);

		return ResponseEntity.status(HttpStatus.CREATED)
				.body(ApiResponse.<EmployeeDto>builder()
						.success(true)
						.message("Employee Created Successfully")
						.data(employeeDto)
						.build());
	}

	@Operation(summary = "Update Employee")
	@PutMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<ApiResponse<EmployeeDto>> updateEmployee(
			@Valid @RequestBody CreateEmployeeRequest createEmployeeRequest,
			@Positive @PathVariable Long id) {

		EmployeeDto employeeDto = employeeService.updateEmployee(id, createEmployeeRequest);

		return ResponseEntity.ok(
				ApiResponse.<EmployeeDto>builder()
				.success(true)
				.message("Employee Updated Successfully")
				.data(employeeDto)
				.build());
	}

	@Operation(summary = "Delete Employee")
	@DeleteMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<ApiResponse<String>> deleteEmployee(@Positive @PathVariable Long id) {

		employeeService.deleteEmployee(id);

		return ResponseEntity.ok(
				ApiResponse.<String>builder()
				.success(true)
				.message("Employee Deleted Successfully")
				.data("Employee with ID " + id + " deleted")
				.build());
	}

	@Operation(summary = "Get Employees By Department")
	@GetMapping("/department/{id}")
	@PreAuthorize("hasAnyRole('ADMIN','USER')")
	public ResponseEntity<ApiResponse<Page<EmployeeDto>>> getEmployeesByDepartment(
			@Positive @PathVariable Long id,
			Pageable pageable) {

		Page<EmployeeDto> employeePage = employeeService.getEmployeesByDepartment(id, pageable);

		return ResponseEntity.ok(
				ApiResponse.<Page<EmployeeDto>>builder()
				.success(true)
				.message("Fetched Employees By Department Successfully")
				.data(employeePage)
				.build());
	}
}