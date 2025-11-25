package com.elton.SQLdatabaseBackendProject.mapper;

import com.elton.SQLdatabaseBackendProject.dto.EmployeeDto;
import com.elton.SQLdatabaseBackendProject.entity.EmployeeEntity;

public class EmployeeMapper {
    public static EmployeeEntity maptoEmployeeEntity( EmployeeDto employeeDto) {
        return new EmployeeEntity(
                employeeDto.getId(),
                employeeDto.getFirstName(),
                employeeDto.getLastName(),
                employeeDto.getEmail()
        );
    }
    public static EmployeeDto maptoEmployeeDto( EmployeeEntity employeeEntity) {
        return new EmployeeDto(
                employeeEntity.getId(),
                employeeEntity.getFirstName(),
                employeeEntity.getLastName(),
                employeeEntity.getEmail()
        );
    }
}
