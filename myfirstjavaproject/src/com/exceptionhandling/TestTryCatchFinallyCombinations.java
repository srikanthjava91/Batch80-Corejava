package com.exceptionhandling;

//final vs finally vs finalize() 
//// ------------------------------------------------- final is a keyword, we
/// can use for variables, methods, classes if we use for variables, we cannot
/// re-assign the values if we use for methods, we cannot override it into child
/// class if we use for class, we cannot extends that class(use for inheritance)
/// ------------------------------------------------- finally is also a keyword
/// and it is a block whenever we use try catch, will use finally also for
/// closing the resources, like Scanner, Connection and so on.... finally block
/// execute, whether there is a problem or not in try block.
/// 
/// 
/// finally block can use without catch also... try finally is possible. Can we
/// write any number of finally block ..? NO Is there any chance to stop finally
/// block .? yes !! By using System.exit(0);
/// 
/// return vs finally
public class TestTryCatchFinallyCombinations {

	public static void main(String[] args) {
		System.out.println("main method started ");

		try {
			System.out.println("in try !!");
//			System.exit(10);
//			System.out.println(10 / 0);
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}

		finally {
			System.out.println("in finally ");
		}

		System.out.println("main method ended ");
	}

}
