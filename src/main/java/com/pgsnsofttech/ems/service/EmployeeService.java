package com.pgsnsofttech.ems.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.pgsnsofttech.ems.dto.CreateEmployeeRequest;
import com.pgsnsofttech.ems.dto.EmployeeDto;
import com.pgsnsofttech.ems.exception.DepartmentNotFoundException;
import com.pgsnsofttech.ems.exception.DuplicateEmailException;
import com.pgsnsofttech.ems.exception.EmployeeNotFoundException;
import com.pgsnsofttech.ems.mapper.EmployeeMapper;
import com.pgsnsofttech.ems.model.Department;
import com.pgsnsofttech.ems.model.Employee;
import com.pgsnsofttech.ems.repository.DepartmentRepository;
import com.pgsnsofttech.ems.repository.EmployeeRepository;

import jakarta.validation.constraints.Positive;

@Service
public class EmployeeService {
	
	private final EmployeeRepository employeeRepository;
	private final EmployeeMapper employeeMapper;
	private final DepartmentRepository departmentRepository;
	
	

	public EmployeeService(EmployeeRepository employeeRepository, EmployeeMapper employeeMapper,
			DepartmentRepository departmentRepository) {
		this.employeeRepository = employeeRepository;
		this.employeeMapper = employeeMapper;
		this.departmentRepository = departmentRepository;
	}

	public Page<EmployeeDto> getAllEmployees(Pageable pageable) {
		Page<Employee> employeePage = employeeRepository.findAll(pageable);
		Page<EmployeeDto> employeeDtosPage = employeePage.map(employeeMapper::mapToEmployeeDto);
		return employeeDtosPage;
	}

	public EmployeeDto getEmployeeById(Long id) {
		Employee employee = employeeRepository.findById(id)
		.orElseThrow(()-> new EmployeeNotFoundException("Employee with ID " + id + " not found"));
		
		return employeeMapper.mapToEmployeeDto(employee);
	}

	public EmployeeDto createEmployee(CreateEmployeeRequest createEmployeeRequest) {
		Department department = departmentRepository.findById(createEmployeeRequest.getDeptId())
		.orElseThrow(() -> new DepartmentNotFoundException("Department with ID " + createEmployeeRequest.getDeptId() + " not found"));
		
		if (employeeRepository.existsByEmail(createEmployeeRequest.getEmail())) {
			throw new DuplicateEmailException("Email already exists ");
		}
		
		Employee employee = employeeMapper.mapToEmployee(createEmployeeRequest, department);
		Employee savedEmployee = employeeRepository.save(employee);
		
		return employeeMapper.mapToEmployeeDto(savedEmployee);
	}

	public EmployeeDto updateEmployee(Long id, CreateEmployeeRequest createEmployeeRequest) {
		Employee employee = employeeRepository.findById(id)
				.orElseThrow(()-> new EmployeeNotFoundException("Employee with ID " + id + " not found"));
		
		Department department = departmentRepository.findById(createEmployeeRequest.getDeptId())
				.orElseThrow(() -> new DepartmentNotFoundException("Department with ID " + createEmployeeRequest.getDeptId() + " not found"));
		
		employeeMapper.updateEmployee(createEmployeeRequest, employee, department);
		
		Employee updatedEmployee = employeeRepository.save(employee);
		
		return employeeMapper.mapToEmployeeDto(updatedEmployee);
	}

	public void deleteEmployee(@Positive Long id) {
		Employee employee = employeeRepository.findById(id)
				.orElseThrow(()-> new EmployeeNotFoundException("Employee with ID " + id + " not found"));
		
		employeeRepository.delete(employee);
		
	}

	public Page<EmployeeDto> getEmployeesByDepartment(Long id, Pageable pageable) {
		departmentRepository.findById(id)
				.orElseThrow(() -> new DepartmentNotFoundException("Department with ID " + id + " not found"));
		
		Page<Employee> employeePage = employeeRepository.findByDepartmentDeptId(id, pageable);
		
		return employeePage.map(employeeMapper::mapToEmployeeDto);
	}

	

}
