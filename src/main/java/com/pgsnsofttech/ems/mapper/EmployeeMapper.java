package com.pgsnsofttech.ems.mapper;

import org.springframework.stereotype.Component;

import com.pgsnsofttech.ems.dto.CreateEmployeeRequest;
import com.pgsnsofttech.ems.dto.EmployeeDto;
import com.pgsnsofttech.ems.model.Department;
import com.pgsnsofttech.ems.model.Employee;

@Component
public class EmployeeMapper {

	public Employee mapToEmployee(CreateEmployeeRequest employeeRequest, Department department) {
		
		return Employee.builder()
				.empName(employeeRequest.getEmpName())
				.email(employeeRequest.getEmail())
				.salary(employeeRequest.getSalary())
				.joiningDate(employeeRequest.getJoiningDate())
				.department(department)
				.build();
	}
	
	public EmployeeDto mapToEmployeeDto(Employee employee) {
		
		return EmployeeDto.builder()
				.empId(employee.getEmpId())
				.empName(employee.getEmpName())
				.email(employee.getEmail())
				.salary(employee.getSalary())
				.deptId(employee.getDepartment().getDeptId())
				.deptName(employee.getDepartment().getDeptName())
				.build();
	}
	
	public void updateEmployee(CreateEmployeeRequest createEmployeeRequest, Employee employee, Department department) {
		employee.setEmpName(createEmployeeRequest.getEmpName());
		employee.setEmail(createEmployeeRequest.getEmail());
		employee.setSalary(createEmployeeRequest.getSalary());
		employee.setJoiningDate(createEmployeeRequest.getJoiningDate());
		employee.setDepartment(department);
	}
}
