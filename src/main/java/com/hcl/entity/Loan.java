package com.hcl.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Loan {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long loanNumber;
	private String loanType;
	private double loanAmount;
	private int repaymentYear;
	private double monthlyDue;
	
	
	@ManyToOne
	@JoinColumn(name="customer_id")
	@JsonBackReference
	private Customer customer;


	public long getLoanNumber() {
		return loanNumber;
	}


	public void setLoanNumber(long loanNumber) {
		this.loanNumber = loanNumber;
	}


	public String getLoanType() {
		return loanType;
	}


	public void setLoanType(String loanType) {
		this.loanType = loanType;
	}


	public double getLoanAmount() {
		return loanAmount;
	}


	public void setLoanAmount(double loanAmount) {
		this.loanAmount = loanAmount;
	}


	public int getRepaymentYear() {
		return repaymentYear;
	}


	public void setRepaymentYear(int repaymentYear) {
		this.repaymentYear = repaymentYear;
	}


	public double getMonthlyDue() {
		return monthlyDue;
	}


	public void setMonthlyDue(double monthlyDue) {
		this.monthlyDue = monthlyDue;
	}


	public Customer getCustomer() {
		return customer;
	}


	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	
	

}
