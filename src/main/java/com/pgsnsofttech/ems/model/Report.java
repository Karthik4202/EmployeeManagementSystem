package com.pgsnsofttech.ems.model;

import java.time.LocalDateTime;

import com.pgsnsofttech.ems.enums.ReportType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "reports")
public class Report {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long reportId;
	
	@Enumerated(EnumType.STRING)
	private ReportType reportType;
	
	@Column(columnDefinition = "TEXT")
	private String reportContent;
	
	private LocalDateTime generatedAt;
}
