package com.oops.inheritance;

import java.util.Scanner;

public class PersonalLoan extends LoanImpl {
	static Scanner sc = new Scanner(System.in);

	void personlaLoanDocInfo() {
		System.out.println("Personal Loan Documents has been submitted successfully !!");
	}

//	@Override
//	public String hello() {
//		return "Hello Personal Loan IMPL";
//	}

	public static void main(String[] args) {
		System.out.println("Welcome to Vcube Personal Loan Banking ");

		////scenario 4: 
		///By Using, Parent Object &  Child reference 
		///We will get Compile time Error.
		///But, You can Type Cast with Child class just for namesake.
		///But, We will get Runtime Error saying that, ClassCastException 
		///
		///Q)Can we store Parent Object into child Reference ..?  
		///No, we cannot store. 
		///In Java, Down-casting is not possible !!
		///

		PersonalLoan p1 = (PersonalLoan) new LoanImpl();//Type mismatch: cannot convert from LoanImpl to PersonalLoan

//		Loan l2 = new LoanImpl();//UpCasting 
//		Object obj = new LoanImpl();

		////Scenario3:
		///By Using, Child Object & Parent reference 
		///we can call, Only the Parent class functionalities,
		///But, Whenever we override the Parent class functionalities into child
		///with different behavior then child class functionalities only can execute is the concept of 
		///Dynamic Method Dispatching.
		///the above process happened with the help of Up-casting.  
		/// 
		///What is Up-casting : 
		///Storing child Object into Parent Reference.
		///
		///Can we store Child Object into Parent Reference ..? YES!!
		///
		///With this up-casting, we can achieve abstraction..!! 
		///we can hide child class functionalities and refer the parent class or interface.
		///but execution can happen for child class functionalities.
		LoanImpl l1 = new PersonalLoan();
//		System.out.println(l1.hello());

//		l1.personlaLoanDocInfo();//CE 

		///Scenario2 : 
		///By using, Parent Object & Parent reference 
		///we can call, Only Parent class functionalities 
		LoanImpl l = new LoanImpl();

		///scenario1 : 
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
