package com.elton.SQLdatabaseBackendProject.repository;

import com.elton.SQLdatabaseBackendProject.entity.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Long> {
}
