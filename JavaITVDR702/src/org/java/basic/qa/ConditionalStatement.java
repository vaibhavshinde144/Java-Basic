package org.java.basic.qa;

public class ConditionalStatement {
	public static void main(String[] args) {
		System.out.println("---------Start--------");
		int age = 10;
		
		if (age >= 18)
		{
			System.out.println("You are eligible for voting");
		}
		System.out.println("---------End--------");
		
		System.out.println("--------Start of the PGM----------");
		int marksofA = 98;
		int marksofB = 98;
		int marksofC = 92;
		if(marksofA > marksofB && marksofB > marksofC)
		{
			System.out.println("A is topper");
		}
		else if(marksofB > marksofA && marksofB > marksofC)
		{
			System.out.println("B is topper");
		}
		else
		{
			System.out.println("C is topper");
		}
		System.out.println("--------End of the PGM----------");
		
		System.out.println("Check whether you are elgiable for voting");
		int agea = 9;
		if(agea >=18)
		{
			System.out.println("You can vote");
		}
		else {
			System.out.println("You can not vote");
		}
		System.out.println("Checking completed");
		
		System.out.println("Start");
		int salaryofgroom = 100000;
		int noofhousegroom = 2;
		
		if(salaryofgroom>=100000)
		{
			if(noofhousegroom >=3)
			{
				System.out.println("Selected - Now you can marry");
			}
			else 
			{
				System.out.println("Rejected - Khud kaghar lo");	
			}
		}
		else
		{
			System.out.println("Rejected - pahle package badhalo");
		}
		System.out.println("End");
		
	}
}
