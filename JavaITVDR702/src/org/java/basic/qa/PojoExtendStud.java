package org.java.basic.qa;

import java.util.Scanner;

public class PojoExtendStud{

	public static void main(String[] args) {
		PojoClassStud s1 = new PojoClassStud();
		try (Scanner scn = new Scanner(System.in)) {
			System.out.println("Enter Student Id :");
			s1.setStudid(scn.nextInt());
			System.out.println("Enter Student Name :");
			s1.setstudname(scn.next());
			System.out.println("Enter Course Name :");
			s1.setCourse(scn.next());
			System.out.println("Enter Fee :");
			s1.setFee(scn.nextFloat());
			System.out.println("Enter Student Class :");
			s1.setStudclass(scn.next());
		}
		System.out.println(s1.toString());
		
	}
}
