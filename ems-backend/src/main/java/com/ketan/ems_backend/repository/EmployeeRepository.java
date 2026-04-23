package com.ketan.ems_backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ketan.ems_backend.entity.Department;
import com.ketan.ems_backend.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long>{
       // Custom query method
    List<Employee> findByDepartment(Department department);
    
    // Optional: Query by department ID directly
    List<Employee> findByDepartmentId(Long departmentId);
}
