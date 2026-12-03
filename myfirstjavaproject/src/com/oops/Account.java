package com.oops;

//POJO : Plain Old Java Object 
//DTO : Data Transfer Object
//Data Model 
public class Account {

	private int accountId;
	private String name;
	private double balance;

	public void setAccountId(int accountId) {
		this.accountId = accountId;
	}

	public int getAccounId() {
		return accountId;
	}

	public void setName(String name) {
		this.name = name + "- Vcube";
	}

	public String getName() {
		return name;
	}

	public void setBalance(double balance) {
		if (balance > 0) {
			this.balance = balance;
		} else {
			System.out.println("invalid Amount !!");
		}
	}

	public double getBalance() {
		return balance;
	}

}
