package org.java.basic.qa;

import java.util.Scanner;

public class EmployeeData {
	private int empid;
	private String empname;
	private String empaddress;
	private String empdept;
	private double salary;
	
	public void getemployee ()
	{
		try (Scanner e1 = new Scanner(System.in)) {
			System.out.println("Enter Employee Id :");
			empid = e1.nextInt();
			System.out.println("Enter Employee Name :");
			empname = e1.next();
			System.out.println("Enter Employee Address :");
			empaddress=e1.next();
			System.out.println("Enter Employee Dept :");
			empdept=e1.next();		
			System.out.println("Enter Employee Salary :");
			salary=e1.nextDouble();
		}
	}
	public void putemployee()
	{
		System.out.println("Employee Id :"+empid);
		System.out.println("Employee Name :"+empname);
		System.out.println("Employee Address :"+empaddress);
		System.out.println("Employee Dept :"+empdept);
		System.out.println("Employee Salary :"+salary);
	}
	public static void main(String[] args) {
		EmployeeData emp1 = new EmployeeData();
		emp1.getemployee();
		System.out.println("Updated Details:");
		emp1.putemployee();
	}
}
