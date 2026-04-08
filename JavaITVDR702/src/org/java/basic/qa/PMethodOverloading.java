package org.java.basic.qa;

public class PMethodOverloading {
	public int addition (int x, int y)
	{
		return (x+y);
	}
	public double addition (double x, double y)
	{
		return (x+y);
	}
	public int addition (int x, int y, int z)
	{
		return (x+y+z);
	}
	
	public static void main(String[] args) {
		PMethodOverloading Mol = new PMethodOverloading();
		System.out.println("Addition of 2 integers :"+Mol.addition(39, 65));
		System.out.println("Addition of 3 integers :"+Mol.addition(22, 33, 44));
		System.out.println("Addition of 2 double :"+Mol.addition(456.123, 78.45523));	
	}
}
