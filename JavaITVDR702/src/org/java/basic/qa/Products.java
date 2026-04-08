package org.java.basic.qa;

public class Products 
{
	int productId;
	String productName;
	double productPrice;
	
	Products()
	{
		productId=100;
		productName="XXXX";
		productPrice=10.1;
	}
	
	Products(int pId, String pName, double pPrice)
	{
		this.productId=pId;
		this.productName=pName;
		this.productPrice=pPrice;
	}

}
