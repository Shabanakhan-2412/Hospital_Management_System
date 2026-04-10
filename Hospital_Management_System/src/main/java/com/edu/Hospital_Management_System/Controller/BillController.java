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

import com.edu.Hospital_Management_System.Bill;
import com.edu.Hospital_Management_System.Doctor;
import com.edu.Hospital_Management_System.Service.BillService;

@RestController
@RequestMapping("/api/bills")
public class BillController {
	
	@Autowired
	private BillService billService;
	
	@GetMapping
	public List<Bill>getAllBills(){
		return billService.getAllBills();
	}
	
	@PostMapping()
	public Bill createBills(@RequestBody Bill bill){
		return billService.createBill(bill);
	}
	
	@GetMapping("/{id}")
	public Optional<Bill> getBillById(@PathVariable Long id) {
		return billService.getBillById(id);
	}
	
	@DeleteMapping("/{id}")
	public void deleteBillById(@PathVariable Long id) {
		billService.deleteBillById(id);
	}
	
	@PutMapping("/{id}")
	public Bill getBillById(@PathVariable Long id,@RequestBody Bill bill) {
		return billService.updateBill(id, bill);
	}
}
