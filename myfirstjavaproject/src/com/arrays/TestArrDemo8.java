package com.arrays;

import java.util.Arrays;

public class TestArrDemo8 {

	public static void main(String[] args) {

		int a[] = { 1, 2, 3 };
		int b[] = { 4, 5, 6 };
		int a1 = a.length;
		int b1 = b.length;
		int max = a1;
		if (b1 > max) {
			max = b1;
		}
		int c[] = new int[max];
		for (int i = 0; i < max; i++) {
			c[i] = a[i] + b[i];
		}

		System.out.println(Arrays.toString(c));
	}
//		int[] a = { 1, 2, 3 };// 0 1 2
//		int[] b = { 4, 5, 6,7 };// 0 1 2
//
//		int[] c = new int[a.length + b.length];// 0 1 2 3 4 5
//
//		for (int i = 0; i < a.length; i++) {
//			c[i] = a[i];
//		}
//
//		for (int j = 0; j < b.length; j++) {
//			c[a.length + j] = b[j];
//		}
//
//		System.out.println(Arrays.toString(c));
//	}

}
