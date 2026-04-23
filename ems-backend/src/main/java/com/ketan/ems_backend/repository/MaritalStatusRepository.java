// MaritalStatusRepository.java
package com.ketan.ems_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ketan.ems_backend.entity.MaritalStatus;

public interface MaritalStatusRepository extends JpaRepository<MaritalStatus, Long> {
}