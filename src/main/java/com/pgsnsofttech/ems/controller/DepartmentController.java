package com.pgsnsofttech.ems.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pgsnsofttech.ems.dto.ApiResponse;
import com.pgsnsofttech.ems.dto.CreateDepartmentRequest;
import com.pgsnsofttech.ems.dto.DepartmentDto;
import com.pgsnsofttech.ems.service.DepartmentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@Tag(name = "Department APIs", description = "Operations related to the department")
@RestController
@RequestMapping("/api/v1/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(
            DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @Operation(summary = "Get All Departments")
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<ApiResponse<Page<DepartmentDto>>> getAllDepartments(
            Pageable pageable) {

        Page<DepartmentDto> departmentPage =
                departmentService.getAllDepartments(pageable);

        return ResponseEntity.ok(
                ApiResponse.<Page<DepartmentDto>>builder()
                        .success(true)
                        .message("Departments Fetched Successfully")
                        .data(departmentPage)
                        .build());
    }

    @Operation(summary = "Create Department")
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<DepartmentDto>> createDepartment(
            @Valid @RequestBody CreateDepartmentRequest createDepartmentRequest) {

        DepartmentDto departmentDto =
                departmentService.createDepartment(createDepartmentRequest);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<DepartmentDto>builder()
                        .success(true)
                        .message("Department Created Successfully")
                        .data(departmentDto)
                        .build());
    }
}