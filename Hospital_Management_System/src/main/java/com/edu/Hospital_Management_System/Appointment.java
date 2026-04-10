package com.edu.Hospital_Management_System;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Appointment {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
private long id;
private long patientId;
private long doctorId;
private String date;

public long getId() {
	return id;
}
public void setId(long id) {
	this.id = id;
}
public long getPatientId() {
	return patientId;
}
public void setPatientId(long patientId) {
	this.patientId = patientId;
}
public long getDoctorId() {
	return doctorId;
}
public void setDoctorId(long doctorId) {
	this.doctorId = doctorId;
}
public String getDate() {
	return date;
}
public void setDate(String date) {
	this.date = date;
}
public Appointment(long id, long patientId, long doctorId, String date) {
	super();
	this.id = id;
	this.patientId = patientId;
	this.doctorId = doctorId;
	this.date = date;
}
public Appointment() {
	super();
}


}
