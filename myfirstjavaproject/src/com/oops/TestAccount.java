package com.oops;

public class TestAccount {

	public static void main(String[] args) {

		Account a = new Account();

		a.setAccountId(123);
		a.setName("Srikanth");
		a.setBalance(-10000.00);

		System.out.println(a.getAccounId());
		System.out.println(a.getName());
		System.out.println(a.getBalance());

//		Accessing the data outside of the classes should stop means the data should be private
//		a.accountId = -123;
//		a.name = null;
//		a.balance = -10000.00;
//
//		System.out.println(a.accountId);
//		System.out.println(a.name);
//		System.out.println(a.balance);

	}

}
