package org.java.basic.qa;

public class SalaryIncreament {
	private int empid;
	private String empname;
	private double salary;
	private double revisedSalary;
	
	SalaryIncreament (int empid, String empname, double salary)
	{
		this.empid=empid;
		this.empname=empname;
		this.salary=salary;
	}
	
	public void ibr(char rating)
	{
		revisedSalary=salary;
		System.out.println("Employee Name :"+empname);
		System.out.println("Your rating is "+rating+" - no increment");
		System.out.println("Revised Salary :"+salary);
	}
	
	public void ibr(int salaryincrement)
	{
		revisedSalary=salary+(salary*salaryincrement/100);
		System.out.println("Employee Name :"+empname);
		System.out.println("Your rating is B");
		System.out.println("Revised Salary :"+revisedSalary);
	}
	
	public void ibr(double salaryincrement)
	{
		revisedSalary=salary+(salary*salaryincrement/100);
		System.out.println("Employee Name :"+empname);
		System.out.println("Your rating is B");
		System.out.println("Revised Salary :"+revisedSalary);
	}

	public void ibr(int salaryincrement, int bonus)
	{
		revisedSalary=salary+(salary*salaryincrement/100)+bonus;
		System.out.println("Employee Name :"+empname);
		System.out.println("Your rating is A");
		System.out.println("Revised Salary :"+revisedSalary);
	}
	
	public void ibr(double salaryincrement, int bonus)
	{
		revisedSalary=salary+(salary*salaryincrement/100)+bonus;
		System.out.println("Employee Name :"+empname);
		System.out.println("Your rating is A");
		System.out.println("Revised Salary :"+revisedSalary);
	}
	
	public void ibr(double salaryincrement, double bonus)
	{
		revisedSalary=salary+(salary*salaryincrement/100)+bonus;
		System.out.println("Employee Name :"+empname);
		System.out.println("Your rating is A");
		System.out.println("Revised Salary :"+revisedSalary);
	}
	
	public void ibr(int salaryincrement, double bonus)
	{
		revisedSalary=salary+(salary*salaryincrement/100)+bonus;
		System.out.println("Employee Name :"+empname);
		System.out.println("Your rating is A");
		System.out.println("Revised Salary :"+revisedSalary);
	}
	
	public void ibr(int salaryincrement, int bonus, int tax)
	{
		revisedSalary=salary+(salary*salaryincrement/100)+bonus-tax;
		System.out.println("Employee Name :"+empname);
		System.out.println("Revised Salary after tax :"+revisedSalary);
	}
	
	public void ibr(int salaryincrement, double bonus, int tax)
	{
		revisedSalary=salary+(salary*salaryincrement/100)+bonus-tax;
		System.out.println("Employee Name :"+empname);
		System.out.println("Revised Salary after tax :"+revisedSalary);
	}
	
	public void ibr(double salaryincrement, int bonus, int tax)
	{
		revisedSalary=salary+(salary*salaryincrement/100)+bonus-tax;
		System.out.println("Employee Name :"+empname);
		System.out.println("Revised Salary after tax :"+revisedSalary);
	}
	
	public void ibr(int salaryincrement, int bonus, double tax)
	{
		revisedSalary=salary+(salary*salaryincrement/100)+bonus-tax;
		System.out.println("Employee Name :"+empname);
		System.out.println("Revised Salary after tax :"+revisedSalary);
	}
	
	public void ibr(double salaryincrement, double bonus, int tax)
	{
		revisedSalary=salary+(salary*salaryincrement/100)+bonus-tax;
		System.out.println("Employee Name :"+empname);
		System.out.println("Revised Salary after tax :"+revisedSalary);
	}
	
	public void ibr(int salaryincrement, double bonus, double tax)
	{
		revisedSalary=salary+(salary*salaryincrement/100)+bonus-tax;
		System.out.println("Employee Name :"+empname);
		System.out.println("Revised Salary after tax :"+revisedSalary);
	}
	
	public void ibr(double salaryincrement, int bonus, double tax)
	{
		revisedSalary=salary+(salary*salaryincrement/100)+bonus-tax;
		System.out.println("Employee Name :"+empname);
		System.out.println("Revised Salary after tax :"+revisedSalary);
	}
	
	public void ibr(double salaryincrement, double bonus, double tax)
	{
		revisedSalary=salary+(salary*salaryincrement/100)+bonus-tax;
		System.out.println("Employee Name :"+empname);
		System.out.println("Revised Salary after tax :"+revisedSalary);
	}

	@Override
	public String toString() {
		return "Salary Increament Details [Employee Id =" + empid + ", Employee Name =" + empname + ", Revised Salary =" + revisedSalary + "]";
	}
	
	
}
