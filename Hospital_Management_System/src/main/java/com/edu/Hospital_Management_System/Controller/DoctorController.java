package com.edu.Hospital_Management_System.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.edu.Hospital_Management_System.Doctor;
import com.edu.Hospital_Management_System.Service.DoctorService;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {
     @Autowired
	private DoctorService doctorService;
	
	@GetMapping
	public List<Doctor>getAllDoctors(){
	return	doctorService.getAllDoctor();
	}
	
	@PostMapping()
	public Doctor createDoctor(@RequestBody Doctor doctor){
		return doctorService.createDoctor(doctor);
	}
	
	@GetMapping("/{id}")
	public Optional<Doctor> getDoctorById(@PathVariable Long id) {
		return doctorService.getDoctorById(id);
	}
	
	@DeleteMapping("/{id}")
	public void deleteDoctorById(@PathVariable Long id) {
		doctorService.deleteDoctorById(id);
	}
	
	@PutMapping("/{id}")
	public Doctor getDoctorById(@PathVariable Long id,@RequestBody Doctor doctor) {
		return doctorService.updateDoctor(id, doctor);
	}
}
