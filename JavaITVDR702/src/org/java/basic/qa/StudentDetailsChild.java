package org.java.basic.qa;

public class StudentDetailsChild extends PersonalDetailsParent
{
	public StudentDetailsChild(String name, long contactno, String emailid) {
		super();
		this.candidateName=name;
		this.candidateContactNo=contactno;
		this.candidateEmail=emailid;
	} 
	
	public void print()
	{
		System.out.println("");
		System.out.println("This is student child class details");
		System.out.println(this.companyName);
		System.out.println(this.candidateName);
		System.out.println(this.candidateContactNo);
		System.out.println(this.candidateEmail);
	}
	

}
