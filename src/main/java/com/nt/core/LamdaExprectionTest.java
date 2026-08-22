package com.nt.core;
interface Arithmetic
{
	public int add(int a, int b);
}
public class LamdaExprectionTest {

	public static void main(String[] args) {
	Arithmetic ar = (int a, int b)->{
		int c =0;
		c = a+ b;
		return c;
	};
	ar.add(20,30);
	System.out.println("Result 1 :: " +ar.add(10, 20));
	
	System.out.println("-----------------------------");
	
	Arithmetic ar1 = (int a, int b)->{
		return a + b;
	};
	ar.add(20,30);
	System.out.println("Result 2 :: " +ar1.add(10, 20));
	
	System.out.println("-----------------------------");
	
	Arithmetic ar3 = (int a, int b)->{
		return a - b;
	};
	ar.add(20,30);
	System.out.println("Result 3 :: " +ar3.add(10, 20));
	
System.out.println("-----------------------------");
	
	Arithmetic ar4 = (int a, int b)->{
		return a * b;
	};
	ar.add(20,30);
	System.out.println("Result 3 AR.hashCode() :: " +ar4.add(10, 20));
	System.out.println("ar object hashCode() :: "+ar4.hashCode());
	System.out.println("ar object className() :: "+ar4.getClass());
	
	
	
	}
}
