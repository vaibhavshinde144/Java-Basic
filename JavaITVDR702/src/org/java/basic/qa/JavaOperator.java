package org.java.basic.qa;

public class JavaOperator {
	double a = 10d;
	double b = 20d;
	
	public static void main(String[] args) {
		double a = 26.56d;
		double b = 12.34d;
		
		//
		JavaOperator JO = new JavaOperator();
		
		System.out.println(a+b);
		System.out.println(a-b);
		System.out.println(a*b);
		System.out.println(a/b);
		System.out.println(a%b);
		System.out.println("Instance"); 
		System.out.println(JO.a+JO.b);
		System.out.println(JO.a-JO.b);
		System.out.println(JO.a*JO.b);
		System.out.println(JO.a/JO.b);
		System.out.println(JO.a%JO.b);
		System.out.println(JO.b%JO.a);
		System.out.println(a=b);
		System.out.println(a+=34.12);
		System.out.println(a-=6);
		System.out.println(a/=2);
		System.out.println(a%=2);
		System.out.println(a*=20);
		System.out.println(a==b);
		System.out.println(a<b);
		System.out.println(a>b);
		System.out.println(a!=b);
		System.out.println(a<=b);
		System.out.println(a>=b);
		System.out.println(a>b&&b>a);
		System.out.println(b>a && a!=b);
		System.out.println(a!=b || a>b);
		a=10;
		System.out.println(a++);
		System.out.println(++a);
		System.out.println(a--);
		System.out.println(--a);
		if(a>b) {
			System.out.println("A is bigger");
		}
		else {
			System.out.println("B is bigger");
		}
	
		int day = 4;
		String dayName;
		String time;
		
		switch (day) {
		case 1:
			dayName = "Monday";
			time = "12";
			break;
		case 2:
			dayName = "Tuesday";
			time = "11";
			break;
		case 3:
			dayName = "Friday";
			time = "10";
			break;
		default:
			dayName = "Sunday";
			time = "9";
		}
		System.out.println(time);
		System.out.println(dayName);
		}
	}