package org.java.basic.qa;

public class NonStaticVariables {
	int a = 2;
	char q = 'D';
	double p = 3534535.678678d;
	boolean f = true;
	long t;
	
	
	public static void main(String[] args) {
		

		//
		NonStaticVariables abc = new NonStaticVariables();
		
		System.out.println(abc.a);
		System.out.println(abc.q);
		System.out.println(abc.p);
		System.out.println(abc.f);
		System.out.println(abc.t);
	}

}
