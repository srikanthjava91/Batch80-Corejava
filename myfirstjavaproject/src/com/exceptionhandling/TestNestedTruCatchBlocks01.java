package com.exceptionhandling;

public class TestNestedTruCatchBlocks01 {

	public static void main(String[] args) {

		 try {
	            throw new ArithmeticException();
	        } catch (ArithmeticException | NullPointerException e) {
	            System.out.println("Catch");
	        } finally {
	            System.out.println("Finally");
	        }
		
		
//		try {
//			int a = 10 / 0;
//		} finally {
//			System.out.println("Finally");
//			int b = 20 / 0;
//		}

//		try {
//			System.out.println("in try -1");
//			System.out.println(10 / 5);
//			try {
//				System.out.println("in  try- 2");
//				System.out.println(10 / 0);
//			}
//
//			catch (Exception e) {
//				System.out.println("in catch - 2");
//
//				try {
//					System.out.println("in try-3");
//					System.out.println(10 / 0);
//				} catch (Exception e1) {
//					System.out.println("in catch-3");
//				} finally {
//					System.out.println("in finally-3");
//				}
//
//			} finally {
//				try {
//					System.out.println("in try-4");
//					System.out.println(10 / 0);
//				} catch (Exception e2) {
//					System.out.println("in catch-4");
//				} finally {
//					System.out.println("in finally-4");
//				}
//				System.out.println("in finally - 2");
//			}
//		} catch (Exception e) {
//			System.out.println("in catch - 1");
//		} finally {
//			System.out.println("in finally - 1");
//		}

	}

}
