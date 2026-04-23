package com.ketan.ems_backend.repository;
// GenderRepository.java

import org.springframework.data.jpa.repository.JpaRepository;

import com.ketan.ems_backend.entity.Gender;

public interface GenderRepository extends JpaRepository<Gender, Long> {
}