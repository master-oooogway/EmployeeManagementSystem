// FamilyMemberRepository.java
package com.ketan.ems_backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ketan.ems_backend.entity.Employee;
import com.ketan.ems_backend.entity.FamilyMember;

public interface FamilyMemberRepository extends JpaRepository<FamilyMember, Long> {
    List<FamilyMember> findByEmployeeId(Long employeeId);
    
    
    // Useful for fetching
    List<FamilyMember> findByEmployee(Employee employee);
    
    @Modifying
    @Query("DELETE FROM FamilyMember fm WHERE fm.employee.id = :employeeId")
    void deleteByEmployeeId(@Param("employeeId") Long employeeId);
    
    @Modifying
    @Query("DELETE FROM FamilyMember fm WHERE fm.employee.id = :employeeId AND fm.id NOT IN :ids")
    void deleteByEmployeeIdAndIdNotIn(
        @Param("employeeId") Long employeeId,
        @Param("ids") List<Long> ids
    );
    @Modifying
    @Query("DELETE FROM FamilyMember fm WHERE fm.employee = :employee")
    void deleteByEmployee(@Param("employee") Employee employee);
    
    @Modifying
    @Query("DELETE FROM FamilyMember fm WHERE fm.employee = :employee AND fm.id NOT IN :ids")
    void deleteByEmployeeAndIdNotIn(
        @Param("employee") Employee employee,
        @Param("ids") List<Long> ids
    );
}