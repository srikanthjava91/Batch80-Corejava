package com.arrays;

public class TestArrDemo14 {

	public static void main(String[] args) {
		System.out.println("main method started ");

		int[][][] arr = { { {1,2,3},{4,5,6},{7,8,9} },
						  { {1,2,3},{4,5,6},{7,8,9} },
						  { {1,2},{3,4},{5,6} } };

//		int[][][] arr = new int[3][3][3];// 0 1 2 --> 0 1 2 --> 0 1 2
//
//		arr[0][0][0] = 100;
//		arr[0][0][1] = 200;
//		arr[0][0][2] = 300;
//
//		arr[0][1][0] = 400;
//		arr[0][1][1] = 500;
//		arr[0][1][2] = 600;
//
//		arr[0][2][0] = 700;
//		arr[0][2][1] = 800;
//		arr[0][2][2] = 900;
//
//		arr[1][1][1] = 1000;
//
//		arr[2][2][2] = 1000;

		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				for (int k = 0; k < arr[i][j].length; k++) {
					System.out.print(arr[i][j][k] + " ");
				}
				System.out.println();
			}
			System.out.println();
		}

//		for (int[][] a2 : arr) {
//			for (int[] a1 : a2) {
//				for (int a : a1) {
//					System.out.print(a + " ");
//				}
//				System.out.println();
//			}
//			System.out.println();
//		}

		System.out.println("main method ended ");
	}
}
