package com.oops.inheritance;

import java.util.Scanner;

public class PersonalLoan extends LoanImpl {
	static Scanner sc = new Scanner(System.in);
	
	void personlaLoanDocInfo(){
		System.out.println("Personal Loan Documents has been submitted successfully !!");
	}

	public static void main(String[] args) {
		System.out.println("Welcome to Vcube Personal Loan Banking ");

		///By using, Child Object & Child Reference 
		///we can call both Parent & Child class functionalities 
		PersonalLoan pl = new PersonalLoan();

		double salary = pl.getCustomerSalary();
		int age = pl.getCustomerAge();
		int cibil = pl.getCibiScore();

		if (salary >= 100000.00 && age >= 23 && (cibil >= 300 && cibil <= 900) && pl.validateAadhar()
				&& pl.validatePan() && pl.validatePhone()) {
			System.out.println("Congrtualtions !! You are eligible for personal Loan ");
			System.out.println("Your Loan Rate Of interest uis : " + pl.getROI());
			pl.personlaLoanDocInfo();
		} else {
			System.out.println("Sorry !! You are rejected for Personal Loan ");
		}

	}

}
