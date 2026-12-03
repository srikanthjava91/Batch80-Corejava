package com.oops;

public class Student {

	int id;
	String name;
	int age;
	String city;
	double feeAmount;

	void studentInfo() {
		System.out.println("ID : " + id);
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", age=" + age + ", city=" + city + ", feeAmount=" + feeAmount
				+ "]";
	}

	public Student(int id, String name, int age, String city, double feeAmount) {
		this.id = id;
		this.name = name;
		this.age = age;
		this.city = city;
		this.feeAmount = feeAmount;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		if (age > 0) {
			this.age = age;
		}
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public double getFeeAmount() {
		return feeAmount;
	}

	public void setFeeAmount(double feeAmount) {
		this.feeAmount = feeAmount;
	}

}
