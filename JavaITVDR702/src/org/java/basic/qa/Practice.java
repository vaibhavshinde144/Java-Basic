package org.java.basic.qa;

public class Practice {

			public int addition(int x, int y){
			return(x+y);}
			public double addition(double x, double y) {
			return(x+y);}
	
			public static void main(String args[]){
			Practice mol = new Practice();
			System.out.println("addition of 2 integer :" + mol.addition(20,30));
			System.out.println("addition of 2 decimal :" + mol.addition(11.11,44.44));
			}
		
	}

