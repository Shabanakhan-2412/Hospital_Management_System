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
import com.edu.Hospital_Management_System.Appointment;
import com.edu.Hospital_Management_System.Service.AppointmentService;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {
	@Autowired
	private AppointmentService appointmentService;
     
	@GetMapping
	public List<Appointment> getAllAppointments(){
		return appointmentService.getAllAppointments();
	}
	
	@PostMapping
	public Appointment createAppointment(@RequestBody Appointment appointment ) {
       return appointmentService.createAppointment(appointment);		
	}
	
	@GetMapping("/{id}")
	public Optional<Appointment> getAppointmentById(@PathVariable Long id) {
       return appointmentService.getAppointmentById(id)	;	
	}
	
	@DeleteMapping("/{id}")
	public void deleteAppointmentById(@PathVariable Long id) {
		appointmentService.deleteAppointmentById(id);
	}
	
	@PutMapping("/{id}")
	public Appointment updateAppointmentById(@PathVariable Long id,@RequestBody Appointment appointment) {
		return appointmentService.updateAppointment(id, appointment);
	}
}
