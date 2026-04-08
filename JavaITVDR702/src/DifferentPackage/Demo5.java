package DifferentPackage;

import org.java.basic.qa.PersonalDetailsParent;

public class Demo5 extends PersonalDetailsParent{
	Demo5 (String name)
	{
		super();
		this.candidateName=name;
	}
	public void print()
	{
		System.out.println(this.companyName);
	}

	
	public static void main(String[] args) {
//		PersonalDetailsParent PDP = new PersonalDetailsParent();
//		PDP.print();
		
		Demo5 d5 = new Demo5("ABC");
		d5.print();
		
		
	}
	

}
