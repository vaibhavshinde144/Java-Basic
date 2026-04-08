package org.java.basic.qa;

public class StaticMemberFunction {
	static double balance;
	
	//example of static method
	// below is static scope or static block. it is not method
	//why we are using static - single turn design pattern
	static
	{
		balance = 500;
	}
	
	public static double addBalance()
	{
		balance = balance + 1000;
		return balance;
	}
	
	public static void main(String[] args) {
		double r5 = StaticMemberFunction.addBalance();
		StaticMemberFunction.balance=800;
		System.out.println("Balance :"+r5);
		double r6 = StaticMemberFunction.addBalance();
		System.out.println("Interest :"+(r6 * 5/100));
	}

}
