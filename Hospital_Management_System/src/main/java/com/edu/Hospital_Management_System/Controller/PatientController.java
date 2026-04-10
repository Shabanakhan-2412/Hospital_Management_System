package com.edu.Hospital_Management_System.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.edu.Hospital_Management_System.Patient;
import com.edu.Hospital_Management_System.Service.PatientService;

@RestController
@RequestMapping("/api/patients")
public class PatientController {
	
    @Autowired
	private PatientService patientService;
	//http://localhost:8080/api/patients?page=1&size=3
	@GetMapping
	public Page<Patient>getAllPatients(@RequestParam(defaultValue = "0")int page,
			                           @RequestParam(defaultValue = "3")int size){
		System.out.println("get all patients");
		return patientService.getAllPatients(page,size);
	}
	
	
	@PostMapping
	public Patient createPatient(@RequestBody Patient patient) {
	return	patientService.createPatient(patient);
	}
	
	@GetMapping("/{id}")
	public Optional<Patient> getById(@PathVariable Long id) {
		return patientService.getPatientById(id);
	}
	
	@DeleteMapping("/{id}")
	public void deleteById(@PathVariable Long id) {
		patientService.deletePatientById(id);
	}
	
	@PutMapping("/{id}")
	public Patient updateById(@PathVariable Long id,@RequestBody Patient patient) {
		return patientService.updatePatient(id, patient);
	}
	
}
