// DesignationRepository.java
package com.ketan.ems_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ketan.ems_backend.entity.Designation;

public interface DesignationRepository extends JpaRepository<Designation, Long> {
}