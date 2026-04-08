package org.java.basic.qa;

public class AccountDetails {
	private int customerId;
	private long accountId;
	private String accountHolderName;
	private double openingBalance;
	
	AccountDetails(int custid, long accid, String accname, double balance)
	{
		customerId=custid;
		accountId=accid;
		accountHolderName=accname;
		openingBalance=balance;
	}
	
	public void deposit (int amount)
	{
		openingBalance=openingBalance+amount;
		System.out.println("Cash deposit was successful");
		System.out.println("New Balance :"+openingBalance);
	}
	public void deposit (double amount)
	{
		openingBalance=openingBalance+amount;
		System.out.println("Cash deposit was successful");
		System.out.println("New Balance :"+openingBalance);
	}
	public void deposit (int amount, String mode)
	{
		openingBalance=openingBalance+amount;
		System.out.println(mode+" deposit was successful");
		System.out.println("New Balance :"+openingBalance);
	}
	public void deposit (String mode, int amount)
	{
		openingBalance=openingBalance+amount;
		System.out.println(mode +" deposit was successful");
		System.out.println("New Balance :"+openingBalance);
	}
	public void deposit (double amount, String mode)
	{
		openingBalance=openingBalance+amount;
		System.out.println(mode+" deposit was successful'");
		System.out.println("New Balance :"+openingBalance);
	}
	public void deposit (String mode, double amount)
	{
		openingBalance=openingBalance+amount;
		System.out.println(mode+" deposit was successful'");
		System.out.println("New Balance :"+openingBalance);
	}

	@Override
	public String toString() {
		return "AccountDetails [customerId=" + customerId + ", accountId=" + accountId + ", accountHolderName="
				+ accountHolderName + ", openingBalance=" + openingBalance + "]";
	}
	


	

}
