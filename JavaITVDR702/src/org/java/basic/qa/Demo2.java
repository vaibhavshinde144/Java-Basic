package org.java.basic.qa;

public class Demo2 {
	public static void main(String[] args) {
		AccountDetails ac1=new AccountDetails(1, 100, "Vaibhav Shinde", 500);
		ac1.deposit(500);
		ac1.deposit(345.60);
		ac1.deposit(35000,"UPI");
		ac1.deposit(456.23,"Cheque");
		ac1.deposit("NEFT", 5000);
		ac1.deposit("RTGS", 9876.12);
		
		System.out.println(ac1.toString());
	}

}
