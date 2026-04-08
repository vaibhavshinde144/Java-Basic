package org.java.basic.qa;

public class Demo4 {
	public static void main(String[] args) {
//		PersonalDetailsParent PDP = new PersonalDetailsParent();
//		PDP.print();
		
		EmployeeDetailsChild EDC = new EmployeeDetailsChild("Vaibhav", 889809265, "vaibhav.shinde144@gmail.com");
		EDC.print();
		
		System.out.println("");
		System.out.println("****Student Child Class print****");
		StudentDetailsChild SDC = new StudentDetailsChild("Kriyansh", 98076423, "kriyansh@gmail.com");
		SDC.print();
	}

}

