package com.elton.SQLdatabaseBackendProject.controller;

import com.elton.SQLdatabaseBackendProject.dto.EmployeeDto;
import com.elton.SQLdatabaseBackendProject.services.impl.EmployeeServicesImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeServicesImpl services;

    @PostMapping
    public ResponseEntity<EmployeeDto> createEmployee(@RequestBody EmployeeDto employeeDto) {
        EmployeeDto employee = services.createEmployee(employeeDto);
        return new  ResponseEntity<>(employee, HttpStatus.CREATED);
    }

    @PutMapping("{id}")
    public ResponseEntity<EmployeeDto> updateEmployee(@RequestBody EmployeeDto employeeDto,@PathVariable("id") Long employeesId){
        EmployeeDto employee = services.updateEmployee(employeeDto,employeesId);
        return ResponseEntity.ok(employee);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable("id" ) Long employeesId){
        services.deleteEmployee(employeesId);
        return ResponseEntity.ok("Employee deleted successfully");
    }

    @GetMapping
    public ResponseEntity<List<EmployeeDto>> getAllEmployees(){
       List <EmployeeDto> employeeDto = services.findAllEmployees();
       return ResponseEntity.ok(employeeDto);
    }

    @GetMapping("{id}")
    public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable("id")  Long employeesId){
        EmployeeDto employeeDto = services.findEmployeeById(employeesId);
        return ResponseEntity.ok(employeeDto);
    }

    }
