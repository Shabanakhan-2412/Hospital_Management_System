package com.edu.Hospital_Management_System.Service;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.edu.Hospital_Management_System.Appointment;
import com.edu.Hospital_Management_System.Repository.AppointmentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class AppointmentService {
	
	private static final Logger logger=LoggerFactory.getLogger(AppointmentService.class);

	@Autowired
private AppointmentRepository appointmentRepository;
	
	public List<Appointment> getAllAppointments() {
		try {
			return appointmentRepository.findAll();
		}catch(Exception e){
			System.out.println("Error msg "+e.getMessage());
			logger.error("An Error occured while fetching of the Appointment: {}", e.getMessage());
		}
		return null;
	}
	
	public Optional<Appointment> getAppointmentById(Long id) {
		try {
			return appointmentRepository.findById(id);
		}catch(Exception e){
			System.out.println("Error msg "+e.getMessage());
			logger.error("An Error occured while fetching the Appointment By id{} :{}", id, e.getMessage());

		}
		return null;
	}
	
	public Appointment createAppointment(Appointment appointment) {
		try {
			return appointmentRepository.save(appointment);
		}catch(Exception e){
			System.out.println("Error msg "+e.getMessage());
		}
		return null;
	}
	
	public void deleteAppointmentById(Long id) {
		try {
			appointmentRepository.deleteById(id);
		}catch(Exception e){
			System.out.println("Error msg "+e.getMessage());
			logger.error("An Error occured while delete the Appointment id{} :{}", id, e.getMessage());

		}
	}
	
	public Appointment updateAppointment(Long id, Appointment updatedAppointment) {
		try {
			Optional<Appointment> existing = appointmentRepository.findById(id);
			if(existing.isPresent()) {
				Appointment app=existing.get();
				app.setPatientId(updatedAppointment.getPatientId());
				app.setDoctorId(updatedAppointment.getDoctorId());
				app.setDate(updatedAppointment.getDate());
				appointmentRepository.save(app);
				return updatedAppointment;
			}
		}catch(Exception e){
			System.out.println("Error msg "+e.getMessage());
			logger.error("An Error occured while updating the Appointment id{} :{}", id, e.getMessage());

		}
		return null;
	}
}
