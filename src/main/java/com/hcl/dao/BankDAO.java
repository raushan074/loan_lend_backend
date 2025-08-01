package com.hcl.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hcl.entity.Customer;
import com.hcl.entity.Loan;
import com.hcl.repository.CustomerRepository;
import com.hcl.repository.LoanRepository;

@Service
public class BankDAO {
	
	@Autowired
	private CustomerRepository customerRepository;

	@Autowired
	private LoanRepository loanRepository;
	
	
	public void addCustomer(Customer customer) {
		
		 customerRepository.save(customer);
	}
	
	public void addLoanToCustomer(Long id, List<Loan>loans) {
		
	   Customer existingCustomer=customerRepository.findById(id).orElseThrow();
	   
	   for(Loan loan:loans) {
		   
		      loan.setCustomer(existingCustomer); 
	   }
	   
	   loanRepository.saveAll(loans);
		
	}
	
	
	public List<Loan>loanWithMaxDueMinYears(){
		
		
		    return loanRepository.loanWithMaxDueMinYears();
	}
	
	
	
	
	

}
