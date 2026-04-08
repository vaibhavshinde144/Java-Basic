package org.java.basic.qa;

public class BankAccunt 
{
	int custId;
	int accountNumber;
	String accountHolderName;
	String accountCurrency;
	double balance;
	
	BankAccunt()
	{
		custId=111234;
		accountNumber=1000005678;
		accountHolderName="Rohit Sharma";
		accountCurrency="INR";
		balance=567800.23d;
	}
	
	BankAccunt(int rimno, int accnumber, String name, String ccy, double amount)
	{
		this.custId = rimno;
		this.accountNumber = accnumber;
		this.accountHolderName = name;
		this.accountCurrency=ccy;
		this.balance = amount;
	}

	
	public static void main (String [] args)
	{
		BankAccunt BA1 = new BankAccunt();
		System.out.println("Customer Id :"+BA1.custId);
		System.out.println("Account Number :"+BA1.accountNumber);
		System.out.println("Customer Name :"+BA1.accountHolderName);
		System.out.println("Account Balance :"+BA1.accountCurrency+" "+BA1.balance);
		
		System.out.println();
		BankAccunt BA2 = new BankAccunt(334234, 1000023478, "Virat Kohli", "INR", 812346.99);
		System.out.println("Customer Id :"+BA2.custId);
		System.out.println("Account Number :"+BA2.accountNumber);
		System.out.println("Customer Name :"+BA2.accountHolderName);
		System.out.println("Account Balance :"+BA2.accountCurrency+" "+BA2.balance);
	}
	
	
}
