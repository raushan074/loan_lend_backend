package com.hcl.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.dao.BankDAO;
import com.hcl.entity.Customer;
import com.hcl.entity.Loan;

@RestController
@RequestMapping("/bank")
public class BankController {
    
	
	@Autowired
	private BankDAO bankDAO;
	
	@PostMapping("/customer")
	public ResponseEntity<String> addCustomer(@RequestBody Customer customer) {
		
		  bankDAO.addCustomer(customer);
		  
		  return ResponseEntity.ok("customer added successfully");
	}
	
	@PostMapping("/customer/{id}/loan")
	public ResponseEntity<String> allocateLoan(@PathVariable("id") Long id ,@RequestBody List<Loan> loans ) {
		bankDAO.addLoanToCustomer(id, loans);
		return ResponseEntity.ok("loan allocate successfully");
		
	}
	
	@GetMapping("/loan-details")
	public ResponseEntity<List<Loan>>loanWithMaxDueMinYears(){
		
		    List<Loan>loanDetails=bankDAO.loanWithMaxDueMinYears(); 
		    return ResponseEntity.ok().body(loanDetails);
	}
}
