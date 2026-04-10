package com.edu.Hospital_Management_System;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Bill {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
private long id;
private long patientId;
private double amount;
private String status;

public Bill(long id, long patientId, double amount, String status) {
	super();
	this.id = id;
	this.patientId = patientId;
	this.amount = amount;
	this.status = status;
}

public Bill() {
	super();
}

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

public double getAmount() {
	return amount;
}

public void setAmount(double amount) {
	this.amount = amount;
}

public String getStatus() {
	return status;
}

public void setStatus(String status) {
	this.status = status;
}



}
