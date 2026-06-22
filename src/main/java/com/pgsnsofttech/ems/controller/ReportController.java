package com.pgsnsofttech.ems.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pgsnsofttech.ems.dto.ApiResponse;
import com.pgsnsofttech.ems.dto.GenerateReportRequestDto;
import com.pgsnsofttech.ems.dto.ReportDto;
import com.pgsnsofttech.ems.service.ReportService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@Tag(name = "Report APIs", description = "Operations related to reports")
@RestController
@RequestMapping("/api/v1/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(
            ReportService reportService) {
        this.reportService = reportService;
    }

    @Operation(summary = "Generate Report")
    @PostMapping("/generate")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<ReportDto>> generateReport(
            @Valid @RequestBody GenerateReportRequestDto generateReportRequestDto) {

        ReportDto reportDto =
                reportService.generateReport(generateReportRequestDto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<ReportDto>builder()
                        .success(true)
                        .message("Report Generated Successfully")
                        .data(reportDto)
                        .build());
    }

    @Operation(summary = "Get Report By Id")
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<ApiResponse<ReportDto>> getReportById(
            @PathVariable Long id) {

        ReportDto reportDto =
                reportService.getReportById(id);

        return ResponseEntity.ok(
                ApiResponse.<ReportDto>builder()
                        .success(true)
                        .message("Report Fetched Successfully")
                        .data(reportDto)
                        .build());
    }
}