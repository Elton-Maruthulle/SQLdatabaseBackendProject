package com.elton.SQLdatabaseBackendProject.services.impl;

import com.elton.SQLdatabaseBackendProject.dto.EmployeeDto;
import com.elton.SQLdatabaseBackendProject.entity.EmployeeEntity;
import com.elton.SQLdatabaseBackendProject.exceptions.ServiceNotFoundException;
import com.elton.SQLdatabaseBackendProject.mapper.EmployeeMapper;
import com.elton.SQLdatabaseBackendProject.repository.EmployeeRepository;
import com.elton.SQLdatabaseBackendProject.services.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@RequiredArgsConstructor
@Service
public class EmployeeServicesImpl implements EmployeeService {

    private final EmployeeRepository repo;

    @Override
    public EmployeeDto createEmployee(EmployeeDto employeeDto) {
        EmployeeEntity employeeEntity = EmployeeMapper.maptoEmployeeEntity(employeeDto);
        EmployeeEntity savedEmployee = repo.save(employeeEntity);
        return EmployeeMapper.maptoEmployeeDto(savedEmployee);
    }

    @Override
    public EmployeeDto updateEmployee(EmployeeDto employeeDto, Long id) {
        EmployeeEntity employeeEntity = repo.findById(id).orElseThrow(() -> new ServiceNotFoundException("Employee with id " + id + " not found"));

        employeeEntity.setFirstName(employeeDto.getFirstName());
        employeeEntity.setLastName(employeeDto.getLastName());
        employeeEntity.setEmail(employeeDto.getEmail());

        EmployeeEntity updatedEmployee = repo.save(employeeEntity);
        return EmployeeMapper.maptoEmployeeDto(updatedEmployee);
    }

    @Override
    public void deleteEmployee(Long id) {
        EmployeeEntity employeeEntity = repo.findById(id).orElseThrow(() -> new ServiceNotFoundException("Employee with id " + id + " not found"));
        repo.delete(employeeEntity);
    }

    @Override
    public List<EmployeeDto> findAllEmployees() {
        List<EmployeeEntity> employeeEntities = repo.findAll();
        return employeeEntities.stream().map(EmployeeMapper::maptoEmployeeDto).toList();
    }

    @Override
    public EmployeeDto findEmployeeById(Long id) {
        EmployeeEntity employeeEntity = repo.findById(id).orElseThrow(() -> new ServiceNotFoundException("Employee with id " + id + " not found"));
        return EmployeeMapper.maptoEmployeeDto(employeeEntity);
    }
}
