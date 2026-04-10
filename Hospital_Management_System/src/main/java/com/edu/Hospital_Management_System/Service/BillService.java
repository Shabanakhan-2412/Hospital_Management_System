package com.edu.Hospital_Management_System.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.edu.Hospital_Management_System.Bill;
import com.edu.Hospital_Management_System.Repository.BillRepository;

@Service
public class BillService {
	
	private static final Logger logger=LoggerFactory.getLogger(BillService.class);

	@Autowired
private BillRepository billRepository;
	
	public List<Bill> getAllBills() {
		try {
			return billRepository.findAll();
		}catch(Exception e){
			System.out.println("Error msg "+e.getMessage());
			logger.error("An Error occured while fetching the bills: {}", e.getMessage(),e);
		}
		return null;
	}
	
	public Optional<Bill> getBillById(Long id) {
		try {
			return billRepository.findById(id);
		}catch(Exception e){
			System.out.println("Error msg "+e.getMessage());
			logger.error("An Error occured while fetching the Bills By id{} :{}", id, e.getMessage(),e);

		}
		return null;
	}
	
	public Bill createBill(Bill bill) {
		try {
			return billRepository.save(bill);
		}catch(Exception e){
			System.out.println("Error msg "+e.getMessage());
		}
		return null;
	}
	
	public void deleteBillById(Long id) {
		try {
			billRepository.deleteById(id);
		}catch(Exception e){
			System.out.println("Error msg "+e.getMessage());
			logger.error("An Error occured while deleting bills id{} :{}", id, e.getMessage(),e);

		}
	}
	
	public Bill updateBill(Long id,Bill updatedbill) {
		try {
			Optional<Bill> existingBill = billRepository.findById(id);
			if(existingBill.isPresent()) {
				Bill b = existingBill.get();
				b.setPatientId(updatedbill.getPatientId());
				b.setAmount(updatedbill.getAmount());
				b.setStatus(updatedbill.getStatus());
				billRepository.save(b);
				return updatedbill;
			}
		}catch(Exception e){
			System.out.println("Error msg "+e.getMessage());
			logger.error("An Error occured while updating the Bill id{} :{}", id, e.getMessage(),e);

		}
		return null;
	}
	
	
}
