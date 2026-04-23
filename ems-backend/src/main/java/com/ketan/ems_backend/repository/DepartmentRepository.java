package com.ketan.ems_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ketan.ems_backend.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long>{
    boolean existsByDepartmentName(String name);
    
    @Query("SELECT COUNT(e) FROM Employee e WHERE e.department.id = :departmentId")
    long countEmployeesInDepartment(Long departmentId);
}
