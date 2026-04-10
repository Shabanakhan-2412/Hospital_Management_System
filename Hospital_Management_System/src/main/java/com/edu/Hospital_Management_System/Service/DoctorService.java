package com.edu.Hospital_Management_System.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.edu.Hospital_Management_System.Bill;
import com.edu.Hospital_Management_System.Doctor;
import com.edu.Hospital_Management_System.Patient;
import com.edu.Hospital_Management_System.Repository.DoctorRepository;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class DoctorService {
	
	private static final Logger logger=LoggerFactory.getLogger(DoctorService.class);

	@Autowired
private DoctorRepository doctorRepository;
	
	public List<Doctor> getAllDoctor() {
		try {
			return doctorRepository.findAll() ;
		}catch(Exception e){
			System.out.println("Error msg "+e.getMessage());
			logger.error("An Error occured while fetching of the Doctors: {}", e.getMessage());
		}
		return null;
	}
	
	public Optional<Doctor> getDoctorById(Long id) {
		try {
			return doctorRepository.findById(id);
		}catch(Exception e){
			System.out.println("Error msg "+e.getMessage());
			logger.error("An Error occured while fetching the Doctor By id{} :{}", id, e.getMessage());

		}
		return null;
	}
	
	public Doctor createDoctor(Doctor doctor) {
		try {
			return doctorRepository.save(doctor);
		}catch(Exception e){
			System.out.println("Error msg "+e.getMessage());
		}
		return null;
	}
	
	public void deleteDoctorById(Long id) {
		try {
			doctorRepository.deleteById(id);
		}catch(Exception e){
			System.out.println("Error msg "+e.getMessage());
			logger.error("An Error occured while delete the doctor id{} :{}", id, e.getMessage());

		}
	}
	
	public Doctor updateDoctor(Long id, Doctor updatedDoctor) {
		try {
			 Optional<Doctor> existDoctor = doctorRepository.findById(id);
			 if(existDoctor.isPresent()) {
				 Doctor d= existDoctor.get();
				 d.setName(updatedDoctor.getName());
				 d.setSpeciality(updatedDoctor.getSpeciality());
				 doctorRepository.save(d);
				 return updatedDoctor;
			 }
		}catch(Exception e){
			System.out.println("Error msg "+e.getMessage());
			logger.error("An Error occured while updating the doctor id{} :{}", id, e.getMessage());

		}
		return null;
	}
	
}
