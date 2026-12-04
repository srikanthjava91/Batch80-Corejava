package com.oops.copy;

class Employee {

	int eid;
	String ename;
	Address1 address;

	public Employee(int eid, String ename, Address1 address) {
		this.eid = eid;
		this.ename = ename;
		this.address = address;
	}

	public Employee(Employee emp) {
		this.eid = emp.eid;
		this.ename = emp.ename;
		this.address = new Address1(emp.address);//Deep Copy 
	}
}

class Address1 {

	String city;

	public Address1(String city) {
		super();
		this.city = city;
	}

	public Address1(Address1 add) {
		this.city = add.city;
	}
}

public class TestDeepCopyDemo1 {

	public static void main(String[] args) {

		Address1 add = new Address1("Guntur");
		Employee emp1 = new Employee(1, "Pavan", add);

		System.out.println(emp1.eid);
		System.out.println(emp1.ename);
		System.out.println(emp1.address.city);
		System.out.println("-----------------------------");

		Employee emp2 = new Employee(emp1);
		System.out.println(emp2.eid);
		System.out.println(emp2.ename);
		System.out.println(emp2.address.city);
		System.out.println("-----------------------------");

		emp2.address.city = "Amalapuram";
		System.out.println(emp2.address.city);// Amalapuram
		System.out.println(emp1.address.city);//

	}

}
