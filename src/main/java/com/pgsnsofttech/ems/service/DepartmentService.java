package com.pgsnsofttech.ems.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.pgsnsofttech.ems.dto.CreateDepartmentRequest;
import com.pgsnsofttech.ems.dto.DepartmentDto;
import com.pgsnsofttech.ems.exception.DepartmentAlreadyExistsException;
import com.pgsnsofttech.ems.mapper.DepartmentMapper;
import com.pgsnsofttech.ems.model.Department;
import com.pgsnsofttech.ems.repository.DepartmentRepository;

@Service
public class DepartmentService {

	private final DepartmentRepository departmentRepository;
	private final DepartmentMapper departmentMapper;
	
	public DepartmentService(DepartmentRepository departmentRepository, DepartmentMapper departmentMapper) {
		this.departmentRepository = departmentRepository;
		this.departmentMapper = departmentMapper;
	}

	public Page<DepartmentDto> getAllDepartments(Pageable pageable) {
		Page<Department> departmentPage = departmentRepository.findAll(pageable);
		
		return departmentPage.map(departmentMapper::mapToDepartmentDto);
	}

	public DepartmentDto createDepartment(CreateDepartmentRequest createDepartmentRequest) {
		
		if(departmentRepository.existsByDeptNameIgnoreCase(createDepartmentRequest.getDeptName())) {
			throw new DepartmentAlreadyExistsException("Department with name "+createDepartmentRequest.getDeptName()+" already exists");
		}
		Department department = departmentMapper.mapToDepartment(createDepartmentRequest);
		Department savedDepartment = departmentRepository.save(department);
		
		return departmentMapper.mapToDepartmentDto(savedDepartment);
	}
	
}
