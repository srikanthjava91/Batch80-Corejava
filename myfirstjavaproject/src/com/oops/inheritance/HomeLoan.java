package com.oops.inheritance;

public class HomeLoan extends LoanImpl {

	void getHomeLoandocInfo() {
		System.out.println("Home Loan Document info submitted successfully !!");
	}

	public static void main(String[] args) {
		System.out.println("Welcome to Vcube Home Loan banking !!");

		HomeLoan hl = new HomeLoan();

		double salary = hl.getCustomerSalary();
		int age = hl.getCustomerAge();
		int cibil = hl.getCibiScore();

		if (salary >= 700000.00 && age >= 22 && (cibil >= 300 && cibil <= 900) && hl.validateAadhar()
				&& hl.validatePan() && hl.validatePhone()) {
			System.out.println("Congrtualtions !! You are eligible for Home Loan ");
			System.out.println("Your Loan Rate Of interest uis : " + hl.getROI());
			hl.getHomeLoandocInfo();
		} else {
			System.out.println("Sorry !! You are rejected for Home Loan ");
		}

	}

}
