// EmployeeStatusRepository.java
package com.ketan.ems_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ketan.ems_backend.entity.EmployeeStatus;

public interface EmployeeStatusRepository extends JpaRepository<EmployeeStatus, Long> {
}