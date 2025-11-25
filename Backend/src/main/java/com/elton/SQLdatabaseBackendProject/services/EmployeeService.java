package com.elton.SQLdatabaseBackendProject.services;

import com.elton.SQLdatabaseBackendProject.dto.EmployeeDto;

import java.util.List;

public interface EmployeeService {
    EmployeeDto createEmployee(EmployeeDto employeeDto);
    EmployeeDto updateEmployee(EmployeeDto employeeDto,  Long id);
    void deleteEmployee(Long id);
    List<EmployeeDto> findAllEmployees();
    EmployeeDto findEmployeeById(Long id);
}
