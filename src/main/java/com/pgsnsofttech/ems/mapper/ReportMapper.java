package com.pgsnsofttech.ems.mapper;

import org.springframework.stereotype.Component;

import com.pgsnsofttech.ems.dto.ReportDto;
import com.pgsnsofttech.ems.model.Report;

@Component
public class ReportMapper {

	public ReportDto mapToReportDto(Report report) {
		
		return ReportDto.builder()
				.reportId(report.getReportId())
				.reportType(report.getReportType().name())
				.reportContent(report.getReportContent())
				.generatedAt(report.getGeneratedAt())
				.build();
		
	}
}
