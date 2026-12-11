package com.oops.inheritance;

import java.sql.SQLException;

//Child class 
public class HomeLoan extends LoanImpl {

	void getHomeLoandocInfo() {
		System.out.println("Home Loan Document info submitted successfully !!");
	}

	///	Rules of Method Overriding : 
///	Rule 1: Method Signature must be same (Method name + parameters)
/// Note : Method return type is not part of Method signature.
/// 
///Rule 2: Method return type must be same until java 1.4 version, but from java 1.5 onwards 
///introduced co-varient return types.
///
///Note : 
///- co-varient return types applicable for only Object Data types.
///- So, even after 1.5 version, 
///		if the parent method return type is Primitive then 
///		the child class method return type must be primitive. 
///- Co-varient return type means, If the Parent class method return any Object data type
/// then the class method can return same object data type or it's sub type.
///
/// ex: If the P --> Number ============> C --> Number, Long, Integer, BigDecimal ......
///		If the P ---> String ============> C ---> String only 
///     If the P ---> Object ============> C --> String, Object, Integer, Number .....
///
///
/// Rule 3: Method scope shouldn't reduced.==> public > protected > default > private  
/// Note : 
///	If the P --> public ===========> C --> public 
/// If the P --> protected ========> C --> protected or public 
/// If the P --> default ==========> C --> default or protected or public 
/// If the P --> private ==========> C --> private methods we cannot override.
///
///  Rule 4: private methods we cannot override, 
///  why because the scope of private is within the class, the visibility only for same class.
///  Note : 
///	If the Parent class method is private, 
///	the same method we can write it in child class with same scope or highest scope 
/// will not consider as method overriding even though method signature is same, 
///	& method return type is same.
/// It will not any CE or RE, its consider as a independent method for that class.
/// but, If we use @Override annotation, we will get CE.
///
/// Rule 5 : static methods we cannot override 
///			Because, static methods can load whenever the class loads, 
///			but overriding is depending on Object creation.
///			static methods can call by using class name but not object.
///
///	Note : keeping same static method in child class will consider as method hiding. 
///			
///	
///Rule 6 : final methods we cannot override 
///		  - the keyword final have such capability to stop overriding.
///			final we can use for variables, methods & class 
///		Note : 
///		If the class is final, all methods inside that class are also final
///		If the class is final, all variables inside that class are not final.
///
///
///Rule 7 : abstract methods must override.
///			abstract methods are available either in interface or abstract class, 
///			Whenever the child implements interface or 
///								extends abstract class 
///			the child class must override the abstract methods for implementation, because, 
///			abstract methods does not provide any implementations.
///
///			- if the child class have one more child class, 
///				which is abstract class can override normal methods as abstract methods. 
///
///
///Rule 8 : EXception Related 
///			If the Parent class method throws any Exception, the child class no need to throws any Exception 
///			But, If the child class throws any Exception , then  the Parent must need to throw the Same Exception 
///or its Parent Exception 
///
///
///

	private String hello() {
		return "Hello Home Loan IMPL";
	}

//	Cannot reduce the visibility of the inherited method from LoanImpl
	@Override
	protected Double getRBILoanROI() throws SQLException{
		return 8.0;
	}

	public static void main(String[] args) throws SQLException {
		System.out.println("Welcome to Vcube Home Loan banking !!");

		HomeLoan hl = new HomeLoan();
		System.out.println(hl.getRBILoanROI());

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
