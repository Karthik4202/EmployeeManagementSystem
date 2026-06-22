package com.pgsnsofttech.ems.mapper;

import org.springframework.stereotype.Component;

import com.pgsnsofttech.ems.dto.CreateDepartmentRequest;
import com.pgsnsofttech.ems.dto.DepartmentDto;
import com.pgsnsofttech.ems.model.Department;

@Component
public class DepartmentMapper {

	public DepartmentDto mapToDepartmentDto(Department department) {

        return DepartmentDto.builder()
                .deptId(department.getDeptId())
                .deptName(department.getDeptName())
                .build();
    }

	public Department mapToDepartment(CreateDepartmentRequest createDepartmentRequest) {
		
		return Department.builder()
				.deptName(createDepartmentRequest.getDeptName())
				.build();
	}
}
