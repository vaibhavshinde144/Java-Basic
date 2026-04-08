package org.java.basic.qa;

public class StaticVariables {
	static int a = 23;
	static boolean b;
	long c = 234232324;
	static double d = 35345.6657d;
	
	protected class InnerClass {
		int z = 45;
	}
	
	private class PClass {
		byte j = 1;
	}
	
	public static void main(String[] args) {
		
		//
		StaticVariables outer = new StaticVariables();
		InnerClass oiu = outer.new InnerClass();
		StaticVariables pvt = new StaticVariables();
		PClass privat = pvt.new PClass();
		
		System.out.println(StaticVariables.a);
		System.out.println(b);
		System.out.println(StaticVariables.d);
		System.out.println(oiu.z);
		System.out.println(privat.j);
	}

}
