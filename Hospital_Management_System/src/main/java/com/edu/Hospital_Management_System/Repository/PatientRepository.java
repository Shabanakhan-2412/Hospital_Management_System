package com.edu.Hospital_Management_System.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.edu.Hospital_Management_System.Patient;

public interface PatientRepository extends JpaRepository<Patient,Long> {

}
