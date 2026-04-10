package com.edu.Hospital_Management_System.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.edu.Hospital_Management_System.Patient;
import com.edu.Hospital_Management_System.Repository.PatientRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
@Service
public class PatientService {
	
	private static final Logger logger=LoggerFactory.getLogger(PatientService.class);

	@Autowired
private PatientRepository patientRepository;

	public Page<Patient> getAllPatients(int page,int size) {
		try {
			Pageable pageble= PageRequest.of(page, size);
			return patientRepository.findAll(pageble);
		}catch(Exception e){
			System.out.println("Error msg "+e.getMessage());
			logger.error("An Error occured while fetching of the partients: {}", e.getMessage(),e);
		}
		return null;
	}
	
	public Optional<Patient> getPatientById(Long id) {
		try {
			return patientRepository.findById(id);
		}catch(Exception e){
			System.out.println("Error msg "+e.getMessage());
			logger.error("An Error occured while fetching the partients By id{} :{}", id, e.getMessage(),e);

		}
		return null;
	}
	
	public Patient createPatient(Patient patient) {
		try {
			return patientRepository.save(patient);
		}catch(Exception e){
			System.out.println("Error msg "+e.getMessage());
		}
		return null;
	}
	
	public void deletePatientById(Long id) {
		try {
			patientRepository.deleteById(id);
		}catch(Exception e){
			System.out.println("Error msg "+e.getMessage());
			logger.error("An Error occured while delete the partients id{} :{}", id, e.getMessage(),e);

		}
	}
	
	public Patient updatePatient(Long id, Patient updatedpatient) {
		try {
			 Optional<Patient> existence = patientRepository.findById(id);
			 if(existence.isPresent()) {
				 Patient p=existence.get();
				 p.setName(updatedpatient.getName());
				 p.setAge(updatedpatient.getAge());
				 p.setGender(updatedpatient.getGender());
				 patientRepository.save(p);
				 return updatedpatient;

			 }else {
				 logger.error("patient with id {}not found",id);
				 return null;
			 }
		}catch(Exception e){
			System.out.println("Error msg "+e.getMessage());
			logger.error("An Error occured while updating the partients id{} :{}", id, e.getMessage(),e);

		}
		return null;
	}
}
