package com.pgsnsofttech.ems.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pgsnsofttech.ems.dto.GenerateReportRequestDto;
import com.pgsnsofttech.ems.dto.ReportDto;
import com.pgsnsofttech.ems.exception.ReportNotFoundException;
import com.pgsnsofttech.ems.mapper.ReportMapper;
import com.pgsnsofttech.ems.model.Department;
import com.pgsnsofttech.ems.model.Employee;
import com.pgsnsofttech.ems.model.Report;
import com.pgsnsofttech.ems.repository.DepartmentRepository;
import com.pgsnsofttech.ems.repository.EmployeeRepository;
import com.pgsnsofttech.ems.repository.ReportRepository;

@Service
public class ReportService {

	private final EmployeeRepository employeeRepository;
	private final DepartmentRepository departmentRepository;
	private final ReportRepository reportRepository;
	private final ReportMapper reportMapper;
	
	public ReportService(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository,
			ReportRepository reportRepository, ReportMapper reportMapper) {
		this.employeeRepository = employeeRepository;
		this.departmentRepository = departmentRepository;
		this.reportRepository = reportRepository;
		this.reportMapper = reportMapper;
	}

	public ReportDto generateReport(GenerateReportRequestDto generateReportRequestDto) {

		String reportContent;
		
		switch(generateReportRequestDto.getReportType()) {
		
		case SALARY:
			reportContent = generateSalaryReport();
			break;
			
		case DEPARTMENT:
			reportContent = generateDepartmentReport();
			break;
			
		case ATTENDANCE:
			reportContent = generateAttendanceReport();
			break;
			
		default:
			throw new IllegalArgumentException("Invalid Report Type");
		}
		
		Report report = Report.builder()
				.reportType(generateReportRequestDto.getReportType())
				.reportContent(reportContent)
				.generatedAt(LocalDateTime.now())
				.build();
		
		Report savedReport = reportRepository.save(report);
		
		return reportMapper.mapToReportDto(savedReport);
	}

	@Transactional(readOnly = true)
	private String generateDepartmentReport() {

	    List<Department> departments =
	            departmentRepository.findAll();

	    StringBuilder report = new StringBuilder();

	    report.append("Department Report\n");
	    report.append("-----------------------\n");

	    report.append("Total Departments : ")
	          .append(departments.size())
	          .append("\n\n");

	    departments.forEach(department -> {

	        report.append("Department Name : ")
	              .append(department.getDeptName())
	              .append("\n");

	        report.append("Employee Count : ")
	              .append(department.getEmployees().size())
	              .append("\n\n");
	    });

	    return report.toString();
	}

	private String generateAttendanceReport() {

	    List<Employee> employees =
	            employeeRepository.findAll();

	    int totalEmployees = employees.size();

	    Random random = new Random();

	    int presentEmployees =
	            random.nextInt(totalEmployees + 1);

	    int absentEmployees =
	            totalEmployees - presentEmployees;

	    double attendancePercentage =
	            totalEmployees == 0
	            ? 0
	            : ((double) presentEmployees / totalEmployees) * 100;

	    StringBuilder report =
	            new StringBuilder();

	    report.append("Attendance Report\n");
	    report.append("-----------------------\n");

	    report.append("Total Employees : ")
	          .append(totalEmployees)
	          .append("\n");

	    report.append("Present Employees : ")
	          .append(presentEmployees)
	          .append("\n");

	    report.append("Absent Employees : ")
	          .append(absentEmployees)
	          .append("\n");

	    report.append("Attendance Percentage : ")
	          .append(String.format("%.2f",
	                  attendancePercentage))
	          .append("%");

	    return report.toString();
	}

	private String generateSalaryReport() {
		List<Employee> employees = employeeRepository.findAll();

		Employee highestSalaryEmployee = employees.stream()
		.max(Comparator.comparing(Employee::getSalary))
		.orElse(null);
		
		Employee lowestSalaryEmployee = employees.stream()
				.min(Comparator.comparing(Employee::getSalary))
				.orElse(null);
		
		BigDecimal averageSalary = employees.stream()
		.map(Employee::getSalary)
		.reduce(BigDecimal.ZERO, BigDecimal::add)
		.divide(BigDecimal.valueOf(employees.size()), 2, RoundingMode.HALF_UP);
		
		StringBuilder report = new StringBuilder();
		
		report.append("Salary Report\n");
	    report.append("-----------------------\n");
	    report.append("Total Employees : ")
	          .append(employees.size())
	          .append("\n");

	    report.append("Highest Salary : ")
	          .append(highestSalaryEmployee.getSalary())
	          .append(" (")
	          .append(highestSalaryEmployee.getEmpName())
	          .append(")\n");

	    report.append("Lowest Salary : ")
	          .append(lowestSalaryEmployee.getSalary())
	          .append(" (")
	          .append(lowestSalaryEmployee.getEmpName())
	          .append(")\n");

	    report.append("Average Salary : ")
	          .append(averageSalary);

	    return report.toString();
	}

	public ReportDto getReportById(Long id) {
		
		Report report = reportRepository.findById(id)
		.orElseThrow(() ->
		new ReportNotFoundException(
				"Report with ID "+id+" not found"));
		
		return reportMapper.mapToReportDto(report);
	}
	
	
}
