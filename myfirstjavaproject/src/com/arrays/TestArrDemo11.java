package com.arrays;

public class TestArrDemo11 {

	public static void main(String[] args) {

		String[][] names = new String[3][3];
		
		names[0][0] = "Srikanth";
		names[0][1] = "Java";
		names[0][2] = "VCUBE";
		
		names[1][0] = "Vishwanath";
		names[1][1] = "J2EE";
		names[1][2] = "VCUBE";
		
		names[2][0] = "Subhan";
		names[2][1] = "Lead";
//		names[2][2] = "VCUBE";
		
		for(String[] names1:names) {
			for(String str:names1) {
				System.out.print(str + " | ");
			}
			System.out.println();
		}
		
	}

}
