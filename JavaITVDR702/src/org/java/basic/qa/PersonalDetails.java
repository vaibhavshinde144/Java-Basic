package org.java.basic.qa;

import java.util.Scanner;

public class PersonalDetails {
	String name;
	char gender;
	String address;
	long mobileNumber;
	float height;
	float weight;
	
	public static void main(String[] args) {
		PersonalDetails PD = new PersonalDetails();
		Scanner SPD = new Scanner(System.in);
		System.out.println("Enter Your Name :");
		PD.name = SPD.next();
		System.out.println("Enter Gender (M or F) :");
		PD.gender=SPD.next().charAt(0);
		System.out.println("Enter Your Address :");
		PD.address=SPD.next();
		System.out.println("Enter Mobile Number :");
		PD.mobileNumber=SPD.nextLong();
		System.out.println("Enter Your Height :");
		PD.height=SPD.nextFloat();
		System.out.println("Enter Your Weight :");
		PD.weight=SPD.nextFloat();
		
		System.out.println("");
		System.out.println("Personal Details:");
		System.out.println("Your Name :"+PD.name);
		System.err.println("Gender :"+PD.gender);
		System.out.println("Your Address :"+PD.address);
		System.out.println("Mobile Number :"+PD.mobileNumber);
		System.out.println("Height :"+PD.height);
		System.out.println("Weight :"+PD.weight);
	}

}
