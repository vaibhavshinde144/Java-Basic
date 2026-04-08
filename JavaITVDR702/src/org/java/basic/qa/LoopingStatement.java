package org.java.basic.qa;

public class LoopingStatement {
public static void main(String[] args) {
	//for loop
	for(int a = 8; a<=10; a++)
	{
		System.out.println(a); 
	}
	System.out.println("End of for loop");
	//dowhileloop
	int b = 8;
	do {
		System.out.println(b);
		++b;
		}
	while(b<=10); 
	System.out.println("End do while loop");
	//while loop
	int c= 10;
	while(c<11)
	{
		System.out.println(c);
		++c;
	}
	System.out.println("PS-print 10-1");
	int d=10;//9
	while (d>0)
	{
		System.out.println(d);
		--d;
	}
	}


}
