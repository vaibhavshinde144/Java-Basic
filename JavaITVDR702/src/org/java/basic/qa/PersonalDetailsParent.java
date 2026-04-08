package org.java.basic.qa;

import javax.swing.plaf.synth.SynthOptionPaneUI;

public class PersonalDetailsParent {
	protected final String companyName = "ITVedant";
	protected String candidateName;
	protected long candidateContactNo;
	protected String candidateEmail;
	
	public PersonalDetailsParent()
	{
		System.out.println("parent class");
	}
	

	public PersonalDetailsParent(String name, long no, String email) {
		this.candidateName=name;
		this.candidateContactNo=no;
		this.candidateEmail=email;
		System.out.println("This is parent class details");
		System.out.println(this.companyName);
		System.out.println(this.candidateName);
		System.out.println(this.candidateContactNo);
		System.out.println(this.candidateEmail);
	}
	
	//if we use "final" word used in method then it will stop to override in child class
	public void print()
	{
		System.out.println(this.companyName);
		System.out.println(this.candidateName);
		System.out.println(this.candidateContactNo);
		System.out.println(this.candidateEmail);
	}
	

}
