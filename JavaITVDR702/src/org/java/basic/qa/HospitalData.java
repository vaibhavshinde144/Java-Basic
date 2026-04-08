package org.java.basic.qa;

import java.util.Scanner;

public class HospitalData {
	private String BillNo;
	private String PatientName;
	private String PatientAddress;
	private long MobileNo;
	private double BillAmount;
	private String PaymentMode;
	private double PaidAmount;
	
	public void getHospitalData()
	{
		Scanner H = new Scanner(System.in);
		System.out.println("Enter Bill No :");
		BillNo = H.next();
		System.out.println("Enter Patient Name :");
		PatientName = H.next();
		System.out.println("Enter Patient Address :");
		PatientAddress = H.next();
		System.out.println("Enter Mobile No :");
		MobileNo = H.nextLong();
		System.out.println("Enter Bill Amount :");
		BillAmount = H.nextDouble();
		System.out.println("Enter Payment Mode :");
		PaymentMode = H.next();
		System.out.println("Enter Paid Amount :");
		PaidAmount = H.nextDouble();
	}
	public void putHospitalData()
	{
		System.out.println("Bill No :"+BillNo);
		System.out.println("Patient Name :"+PatientName);
		System.out.println("Patient Address :"+PatientAddress);
		System.out.println("Mobile No :"+MobileNo);
		System.out.println("Bill Amount :"+BillAmount);
		System.out.println("Payment Mode :"+PaymentMode);
		System.out.println("Paid Amount :"+PaidAmount);
		System.out.println("Outstanding Amount :" + (BillAmount - PaidAmount));
	}
	public static void main(String[] args) {
		HospitalData H1 = new HospitalData();
		H1.getHospitalData();
		H1.putHospitalData();
		
	}
	
	
}
