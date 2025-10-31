package com.institute.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.institute.model.Institute;

@Repository
public interface InstituteRepository extends JpaRepository<Institute, Integer>{

}
