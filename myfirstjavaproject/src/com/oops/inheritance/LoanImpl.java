package com.oops.inheritance;

import java.io.IOError;
import java.io.IOException;
import java.sql.SQLException;
import java.util.Scanner;

//Parent class 
public class LoanImpl implements Loan {

	static Scanner sc = new Scanner(System.in);

	protected Number getRBILoanROI() throws SQLException{
		return 6.0;
	}

	private String hello() {
		return "Hello Loan IMPL";
	}

	@Override
	public double getCustomerSalary() {
		System.out.println("Enter your salary : ");
		double salary = sc.nextDouble();
		return salary;
	}

	@Override
	public int getCustomerAge() {
		System.out.println("Enter your age : ");
		int age = sc.nextInt();
		return age;
	}

	@Override
	public int getCibiScore() {
		System.out.println("Enter your cibil : ");
		int cibil = sc.nextInt();
		return cibil;
	}

	@Override
	public double getROI() {
		System.out.println("Validating Cibil ");
		double roi = 14.0;

		int cibil = getCibiScore();

		if (cibil >= 750 && cibil <= 900) {
			System.out.println("Your Cibil is Excellent :");
			roi = roi - 5.0;// 9%
		} else if (cibil >= 700 && cibil < 750) {
			System.out.println("Your Cibil is Good  :");
			roi = roi - 4.0;// 10%
		} else if (cibil >= 650 && cibil < 700) {
			System.out.println("Your Cibil is Average : ");
			roi = roi - 3.0;
		} else if (cibil >= 300 && cibil < 650) {
			System.out.println("Your Cibil is in Risky : ");
			roi = roi - 1.0;
		} else {
			System.err.println("Invalid Cibil !!");
		}

		return roi;

	}

	@Override
	public boolean validateAadhar() {
		System.out.println("Enter your aadhar ");
		String aadhar = sc.next();
		boolean isValid = aadhar.matches("[2-9]{1}[0-9]{11}");
		return isValid;
	}

	// abcde1234h
	@Override
	public boolean validatePan() {
		System.out.println("Ënter you PAN Deatils : ");
		String pan = sc.next();
		boolean isValid = pan.matches("[A-Z/a-z]{5}[0-9]{4}[A-Z/a-z]");
		return isValid;
	}

	@Override
	public boolean validatePhone() {
		System.out.println("Enter phone number : ");
		String phone = sc.next();
		boolean isValid = phone.matches("[6-9]{1}[0-9]{9}");
		return isValid;
	}

}
