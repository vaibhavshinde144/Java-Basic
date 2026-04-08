package org.java.basic.qa;

public class Demo1 {
	public static void main(String[] args) {
		Products Obj = new Products();
		
		System.out.println(Obj.productId);
		System.out.println(Obj.productName);
		System.out.println(Obj.productPrice);
		
		Products Obj2 = new Products(50,"YYYY",123.67);
		System.out.println(Obj2.productId);
		System.out.println(Obj2.productName);
		System.out.println(Obj2.productPrice);
		
		BankAccFunctions BA4 = new BankAccFunctions();
		
	}

}
