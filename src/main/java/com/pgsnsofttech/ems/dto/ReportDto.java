package com.pgsnsofttech.ems.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReportDto {

	private Long reportId;
	
	private String reportType;
	
	private String reportContent;
	
	private LocalDateTime generatedAt;
}
