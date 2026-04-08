package org.java.basic.qa;

public class Demo3 {
	public static void main(String[] args) {
		SalaryIncreament SI = new SalaryIncreament(11234, "ABC", 45678.12);
		SI.ibr(12,100000);
		System.out.println("");
		System.out.println(SI.toString());
		System.out.println("");
		SI.ibr(12,100000,10000);
	
		
	}

}
