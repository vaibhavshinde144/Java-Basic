package org.java.basic.qa;

public class BankAccFunctions {
	double balance;
	
	BankAccFunctions()
	{
		balance = 500;
	}

	// Learning the member functions 
//	public void addBalance()
//	{
//		balance += 1000;
//		System.out.println("Balance :"+balance);
//	}
	
	public double addBalance1()
	{
		balance = balance +1000;
		return balance;
	}
	
	public static void main(String[] args) {
		BankAccFunctions BA3 = new BankAccFunctions();
//		BA3.addBalance();
//		BA3.addBalance();
//		BA3.addBalance();
		
		double r1=BA3.addBalance1();
		double r2=BA3.addBalance1();
		double r3=BA3.addBalance1();
		System.out.println("Balance :"+r1);
		System.out.println("Balance :"+r2);
		System.out.println("Balance (including GST) :"+(r3 + (r3*18/100)));
		
		System.out.println("Latest Balance :"+BA3.addBalance1());
		
	}

}
