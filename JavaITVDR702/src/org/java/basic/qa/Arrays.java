package org.java.basic.qa;

public class Arrays {
	public static void main(String[] args) {
	int [] arr = new int [4];
	arr [0] = 240;
	arr [1] = 500;
	arr [2] = 780;
	arr [3] = 123;
	
	System.out.println(arr[0]);
	System.out.println(arr[1]);	
	
	System.out.println("The Array Size is "+arr.length);
	
	for(int i=0;i<=arr.length-1; i++) {
		System.out.println(arr[i]);
	}
	
	System.out.println("Reverse Array Print");
	
	for(int i=arr.length-1; i>=0; i--) {
		System.out.println(arr[i]);
	}

	int a [][] = new int [2][2];
	a[0][0]=12;
	a[0][1]=14;
	a[1][0]=16;
	a[1][1]=18;
	
	System.out.println(a[0][1]);
	System.out.println(a[1][1]);
	
	int f [][] = {{34,78},{67,90},{66,11}};
	for(int o=0;o<f.length;o++) {
		for(int j=0;j<f[o].length;j++) {
		System.out.print(f[o][j]+" ");
	}
		System.out.println();
	}
	}



}

