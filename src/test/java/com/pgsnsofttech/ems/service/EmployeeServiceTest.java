package com.pgsnsofttech.ems.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import com.pgsnsofttech.ems.dto.CreateEmployeeRequest;
import com.pgsnsofttech.ems.dto.EmployeeDto;
import com.pgsnsofttech.ems.exception.DepartmentNotFoundException;
import com.pgsnsofttech.ems.exception.DuplicateEmailException;
import com.pgsnsofttech.ems.exception.EmployeeNotFoundException;
import com.pgsnsofttech.ems.mapper.EmployeeMapper;
import com.pgsnsofttech.ems.model.Department;
import com.pgsnsofttech.ems.model.Employee;
import com.pgsnsofttech.ems.repository.DepartmentRepository;
import com.pgsnsofttech.ems.repository.EmployeeRepository;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

@InjectMocks
private EmployeeService employeeService;

@Mock
private EmployeeRepository employeeRepository;

@Mock
private DepartmentRepository departmentRepository;

@Mock
private EmployeeMapper employeeMapper;

@Test
void getEmployeeById_ShouldReturnEmployeeDto_WhenEmployeeExists() {

    Employee employee = new Employee();
    employee.setEmpId(1L);

    EmployeeDto dto = new EmployeeDto();
    dto.setEmpId(1L);

    when(employeeRepository.findById(1L))
            .thenReturn(Optional.of(employee));

    when(employeeMapper.mapToEmployeeDto(employee))
            .thenReturn(dto);

    EmployeeDto result = employeeService.getEmployeeById(1L);

    assertNotNull(result);
    assertEquals(1L, result.getEmpId());

    verify(employeeRepository).findById(1L);
    verify(employeeMapper).mapToEmployeeDto(employee);
}

@Test
void getEmployeeById_ShouldThrowEmployeeNotFoundException_WhenEmployeeDoesNotExist() {

    when(employeeRepository.findById(1L))
            .thenReturn(Optional.empty());

    assertThrows(
            EmployeeNotFoundException.class,
            () -> employeeService.getEmployeeById(1L));

    verify(employeeRepository).findById(1L);
}

@Test
void createEmployee_ShouldReturnEmployeeDto_WhenEmployeeCreatedSuccessfully() {

    CreateEmployeeRequest request =
            CreateEmployeeRequest.builder()
                    .empName("Karthik")
                    .email("karthik@gmail.com")
                    .salary(BigDecimal.valueOf(50000))
                    .joiningDate(LocalDate.now())
                    .deptId(1L)
                    .build();

    Department department =
            Department.builder()
                    .deptId(1L)
                    .deptName("IT")
                    .build();

    Employee employee =
            Employee.builder()
                    .empName("Karthik")
                    .email("karthik@gmail.com")
                    .salary(BigDecimal.valueOf(50000))
                    .department(department)
                    .joiningDate(LocalDate.now())
                    .build();

    Employee savedEmployee =
            Employee.builder()
                    .empId(100L)
                    .empName("Karthik")
                    .email("karthik@gmail.com")
                    .salary(BigDecimal.valueOf(50000))
                    .department(department)
                    .joiningDate(LocalDate.now())
                    .build();

    EmployeeDto dto =
            EmployeeDto.builder()
                    .empId(100L)
                    .empName("Karthik")
                    .email("karthik@gmail.com")
                    .salary(BigDecimal.valueOf(50000))
                    .deptId(1L)
                    .deptName("IT")
                    .build();

    when(departmentRepository.findById(1L))
            .thenReturn(Optional.of(department));

    when(employeeRepository.existsByEmail("karthik@gmail.com"))
            .thenReturn(false);

    when(employeeMapper.mapToEmployee(request, department))
            .thenReturn(employee);

    when(employeeRepository.save(employee))
            .thenReturn(savedEmployee);

    when(employeeMapper.mapToEmployeeDto(savedEmployee))
            .thenReturn(dto);

    EmployeeDto result =
            employeeService.createEmployee(request);

    assertNotNull(result);
    assertEquals(100L, result.getEmpId());
    assertEquals("Karthik", result.getEmpName());

    verify(departmentRepository).findById(1L);
    verify(employeeRepository).existsByEmail("karthik@gmail.com");
    verify(employeeMapper).mapToEmployee(request, department);
    verify(employeeRepository).save(employee);
    verify(employeeMapper).mapToEmployeeDto(savedEmployee);
}

@Test
void createEmployee_ShouldThrowDepartmentNotFoundException_WhenDepartmentDoesNotExist() {

    CreateEmployeeRequest request =
            CreateEmployeeRequest.builder()
                    .empName("Karthik")
                    .email("karthik@gmail.com")
                    .salary(BigDecimal.valueOf(50000))
                    .joiningDate(LocalDate.now())
                    .deptId(1L)
                    .build();

    when(departmentRepository.findById(1L))
            .thenReturn(Optional.empty());

    assertThrows(
            DepartmentNotFoundException.class,
            () -> employeeService.createEmployee(request));

    verify(departmentRepository).findById(1L);
}

@Test
void createEmployee_ShouldThrowDuplicateEmailException_WhenEmailAlreadyExists() {

    CreateEmployeeRequest request =
            CreateEmployeeRequest.builder()
                    .empName("Karthik")
                    .email("karthik@gmail.com")
                    .salary(BigDecimal.valueOf(50000))
                    .joiningDate(LocalDate.now())
                    .deptId(1L)
                    .build();

    Department department =
            Department.builder()
                    .deptId(1L)
                    .deptName("IT")
                    .build();

    when(departmentRepository.findById(1L))
            .thenReturn(Optional.of(department));

    when(employeeRepository.existsByEmail("karthik@gmail.com"))
            .thenReturn(true);

    assertThrows(
            DuplicateEmailException.class,
            () -> employeeService.createEmployee(request));

    verify(departmentRepository).findById(1L);
    verify(employeeRepository).existsByEmail("karthik@gmail.com");
}

@Test
void updateEmployee_ShouldReturnUpdatedEmployee_WhenEmployeeAndDepartmentExist() {

    CreateEmployeeRequest request =
            CreateEmployeeRequest.builder()
                    .empName("Updated")
                    .email("updated@gmail.com")
                    .salary(BigDecimal.valueOf(60000))
                    .joiningDate(LocalDate.now())
                    .deptId(1L)
                    .build();

    Department department =
            Department.builder()
                    .deptId(1L)
                    .deptName("IT")
                    .build();

    Employee employee =
            Employee.builder()
                    .empId(1L)
                    .build();

    EmployeeDto dto =
            EmployeeDto.builder()
                    .empId(1L)
                    .empName("Updated")
                    .deptName("IT")
                    .build();

    when(employeeRepository.findById(1L))
            .thenReturn(Optional.of(employee));

    when(departmentRepository.findById(1L))
            .thenReturn(Optional.of(department));

    when(employeeRepository.save(employee))
            .thenReturn(employee);

    when(employeeMapper.mapToEmployeeDto(employee))
            .thenReturn(dto);

    EmployeeDto result =
            employeeService.updateEmployee(1L, request);

    assertNotNull(result);
    assertEquals("Updated", result.getEmpName());

    verify(employeeRepository).findById(1L);
    verify(departmentRepository).findById(1L);
    verify(employeeMapper).updateEmployee(request, employee, department);
    verify(employeeRepository).save(employee);
}

@Test
void updateEmployee_ShouldThrowEmployeeNotFoundException_WhenEmployeeDoesNotExist() {

    CreateEmployeeRequest request =
            CreateEmployeeRequest.builder()
                    .deptId(1L)
                    .build();

    when(employeeRepository.findById(1L))
            .thenReturn(Optional.empty());

    assertThrows(
            EmployeeNotFoundException.class,
            () -> employeeService.updateEmployee(1L, request));

    verify(employeeRepository).findById(1L);
}

@Test
void updateEmployee_ShouldThrowDepartmentNotFoundException_WhenDepartmentDoesNotExist() {

    CreateEmployeeRequest request =
            CreateEmployeeRequest.builder()
                    .deptId(1L)
                    .build();

    Employee employee =
            Employee.builder()
                    .empId(1L)
                    .build();

    when(employeeRepository.findById(1L))
            .thenReturn(Optional.of(employee));

    when(departmentRepository.findById(1L))
            .thenReturn(Optional.empty());

    assertThrows(
            DepartmentNotFoundException.class,
            () -> employeeService.updateEmployee(1L, request));

    verify(employeeRepository).findById(1L);
    verify(departmentRepository).findById(1L);
}

@Test
void deleteEmployee_ShouldDeleteEmployee_WhenEmployeeExists() {

    Employee employee =
            Employee.builder()
                    .empId(1L)
                    .build();

    when(employeeRepository.findById(1L))
            .thenReturn(Optional.of(employee));

    employeeService.deleteEmployee(1L);

    verify(employeeRepository).findById(1L);
    verify(employeeRepository).delete(employee);
}

@Test
void deleteEmployee_ShouldThrowEmployeeNotFoundException_WhenEmployeeDoesNotExist() {

    when(employeeRepository.findById(1L))
            .thenReturn(Optional.empty());

    assertThrows(
            EmployeeNotFoundException.class,
            () -> employeeService.deleteEmployee(1L));

    verify(employeeRepository).findById(1L);
}

@Test
void getEmployeesByDepartment_ShouldReturnEmployees_WhenDepartmentExists() {

    Pageable pageable = PageRequest.of(0, 10);

    Department department =
            Department.builder()
                    .deptId(1L)
                    .deptName("IT")
                    .build();

    Employee employee =
            Employee.builder()
                    .empId(1L)
                    .department(department)
                    .build();

    EmployeeDto dto =
            EmployeeDto.builder()
                    .empId(1L)
                    .deptId(1L)
                    .deptName("IT")
                    .build();

    Page<Employee> employeePage =
            new PageImpl<>(List.of(employee));

    when(departmentRepository.findById(1L))
            .thenReturn(Optional.of(department));

    when(employeeRepository.findByDepartmentDeptId(1L, pageable))
            .thenReturn(employeePage);

    when(employeeMapper.mapToEmployeeDto(employee))
            .thenReturn(dto);

    Page<EmployeeDto> result =
            employeeService.getEmployeesByDepartment(1L, pageable);

    assertEquals(1, result.getTotalElements());

    verify(employeeRepository)
            .findByDepartmentDeptId(1L, pageable);
}

@Test
void getEmployeesByDepartment_ShouldThrowDepartmentNotFoundException_WhenDepartmentDoesNotExist() {

    Pageable pageable = PageRequest.of(0, 10);

    when(departmentRepository.findById(1L))
            .thenReturn(Optional.empty());

    assertThrows(
            DepartmentNotFoundException.class,
            () -> employeeService.getEmployeesByDepartment(1L, pageable));

    verify(departmentRepository).findById(1L);
}

@Test
void getAllEmployees_ShouldReturnPageOfEmployeeDtos() {

    Pageable pageable = PageRequest.of(0, 10);

    Department department =
            Department.builder()
                    .deptId(1L)
                    .deptName("IT")
                    .build();

    Employee employee =
            Employee.builder()
                    .empId(1L)
                    .department(department)
                    .build();

    EmployeeDto dto =
            EmployeeDto.builder()
                    .empId(1L)
                    .deptId(1L)
                    .deptName("IT")
                    .build();

    Page<Employee> employeePage =
            new PageImpl<>(List.of(employee));

    when(employeeRepository.findAll(pageable))
            .thenReturn(employeePage);

    when(employeeMapper.mapToEmployeeDto(employee))
            .thenReturn(dto);

    Page<EmployeeDto> result =
            employeeService.getAllEmployees(pageable);

    assertNotNull(result);
    assertEquals(1, result.getTotalElements());

    verify(employeeRepository).findAll(pageable);
}

}
