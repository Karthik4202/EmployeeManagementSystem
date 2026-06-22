package com.pgsnsofttech.ems.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pgsnsofttech.ems.model.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long>{

	boolean existsByDeptNameIgnoreCase(String deptName);

}
