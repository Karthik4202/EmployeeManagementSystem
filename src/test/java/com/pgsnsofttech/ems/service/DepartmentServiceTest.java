package com.pgsnsofttech.ems.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import com.pgsnsofttech.ems.dto.CreateDepartmentRequest;
import com.pgsnsofttech.ems.dto.DepartmentDto;
import com.pgsnsofttech.ems.exception.DepartmentAlreadyExistsException;
import com.pgsnsofttech.ems.mapper.DepartmentMapper;
import com.pgsnsofttech.ems.model.Department;
import com.pgsnsofttech.ems.repository.DepartmentRepository;

@ExtendWith(MockitoExtension.class)
class DepartmentServiceTest {

@InjectMocks
private DepartmentService departmentService;

@Mock
private DepartmentRepository departmentRepository;

@Mock
private DepartmentMapper departmentMapper;

@Test
void getAllDepartments_ShouldReturnPageOfDepartmentDtos() {

    Pageable pageable = PageRequest.of(0, 10);

    Department department =
            Department.builder()
                    .deptId(1L)
                    .deptName("IT")
                    .build();

    DepartmentDto dto =
            DepartmentDto.builder()
                    .deptId(1L)
                    .deptName("IT")
                    .build();

    Page<Department> departmentPage =
            new PageImpl<>(List.of(department));

    when(departmentRepository.findAll(pageable))
            .thenReturn(departmentPage);

    when(departmentMapper.mapToDepartmentDto(department))
            .thenReturn(dto);

    Page<DepartmentDto> result =
            departmentService.getAllDepartments(pageable);

    assertNotNull(result);
    assertEquals(1, result.getTotalElements());
    assertEquals("IT",
            result.getContent().get(0).getDeptName());

    verify(departmentRepository).findAll(pageable);
    verify(departmentMapper)
            .mapToDepartmentDto(department);
}

@Test
void createDepartment_ShouldCreateDepartmentSuccessfully() {

    CreateDepartmentRequest request =
            CreateDepartmentRequest.builder()
                    .deptName("IT")
                    .build();

    Department department =
            Department.builder()
                    .deptName("IT")
                    .build();

    Department savedDepartment =
            Department.builder()
                    .deptId(1L)
                    .deptName("IT")
                    .build();

    DepartmentDto dto =
            DepartmentDto.builder()
                    .deptId(1L)
                    .deptName("IT")
                    .build();

    when(departmentRepository
            .existsByDeptNameIgnoreCase("IT"))
            .thenReturn(false);

    when(departmentMapper
            .mapToDepartment(request))
            .thenReturn(department);

    when(departmentRepository.save(department))
            .thenReturn(savedDepartment);

    when(departmentMapper
            .mapToDepartmentDto(savedDepartment))
            .thenReturn(dto);

    DepartmentDto result =
            departmentService.createDepartment(request);

    assertNotNull(result);
    assertEquals(1L, result.getDeptId());
    assertEquals("IT", result.getDeptName());

    verify(departmentRepository)
            .existsByDeptNameIgnoreCase("IT");

    verify(departmentMapper)
            .mapToDepartment(request);

    verify(departmentRepository)
            .save(department);

    verify(departmentMapper)
            .mapToDepartmentDto(savedDepartment);
}

@Test
void createDepartment_ShouldThrowDepartmentAlreadyExistsException_WhenDepartmentAlreadyExists() {

    CreateDepartmentRequest request =
            CreateDepartmentRequest.builder()
                    .deptName("IT")
                    .build();

    when(departmentRepository
            .existsByDeptNameIgnoreCase("IT"))
            .thenReturn(true);

    assertThrows(
            DepartmentAlreadyExistsException.class,
            () -> departmentService
                    .createDepartment(request)
    );

    verify(departmentRepository)
            .existsByDeptNameIgnoreCase("IT");
}

}
