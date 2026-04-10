package com.edu.Hospital_Management_System.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.edu.Hospital_Management_System.Bill;

public interface BillRepository extends JpaRepository<Bill, Long> {

}
