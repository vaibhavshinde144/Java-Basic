package org.java.basic.qa;

public class EmployeeDetailsChild extends PersonalDetailsParent {
	EmployeeDetailsChild(String name, long contactno, String emailid)
	{
		super("XYZ", 2356576, "xyz@gmail.com");
		this.candidateName=name;
		this.candidateContactNo=contactno;
		this.candidateEmail=emailid;
	}

	public void print()
	{
		System.out.println("");
		System.out.println("This is child class details");
		System.out.println(this.companyName);
		System.out.println(this.candidateName);
		System.out.println(this.candidateContactNo);
		System.out.println(this.candidateEmail);
	}
}
