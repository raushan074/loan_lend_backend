package com.hcl.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.hcl.entity.Loan;

public interface LoanRepository extends JpaRepository<Loan, Long> {

	
	

	@Query("SELECT l FROM Loan l WHERE l.monthlyDue=(SELECT MAX(l2.monthlyDue) FROM Loan l2)"+"OR l.repaymentYear =(SELECT MIN(l3.repaymentYear) FROM  Loan l3)")
     List<Loan>loanWithMaxDueMinYears();

}
