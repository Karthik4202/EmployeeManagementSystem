package com.pgsnsofttech.ems.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.pgsnsofttech.ems.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long>{

	boolean existsByEmail(String email);

	Page<Employee> findByDepartmentDeptId(Long id, Pageable pageable);

}
