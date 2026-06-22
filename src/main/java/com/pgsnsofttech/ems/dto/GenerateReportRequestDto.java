package com.pgsnsofttech.ems.dto;

import com.pgsnsofttech.ems.enums.ReportType;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GenerateReportRequestDto {

	@NotNull(message = "Report Type is required")
	private ReportType reportType;
}
