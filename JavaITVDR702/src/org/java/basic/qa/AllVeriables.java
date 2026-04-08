package org.java.basic.qa;

import org.java.basic.qa.StaticVariables.InnerClass;

public class AllVeriables {

	short k = 1234;
	byte d;
	static byte t = 4;
	static float n;
	
	public static void main(String[] args) {
		
	char k = 'D';
	boolean a=true;
	
	//
	AllVeriables all = new AllVeriables();
	NonStaticVariables po = new NonStaticVariables();
	StaticVariables ert = new StaticVariables();
	InnerClass nbv = ert.new InnerClass();
	
	System.out.println(k);
	System.out.println(a);
	System.err.println(AllVeriables.t);
	System.out.println(AllVeriables.n);
	System.out.println(all.d);
	System.out.println(all.k);
	System.out.println(StaticVariables.b);
	System.out.println(po.a);
	System.out.println(ert.c);
	System.out.println(nbv.z);
	
	}
}










