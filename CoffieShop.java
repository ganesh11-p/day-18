package com.codegnan.OOP;

public class CoffieShop {
	String type;
	String size;
	String sugar;
public CoffieShop(String type, String size, String sugar) {
	this.type = type;
	this.size = size;
	this.sugar = sugar;
}
public void displayOrder() {
	System.out.println("Coffie type "+type);
	System.out.println("Coffie size "+size);
	System.out.println("Coffie has sugar "+sugar);
}
	public static void main(String[] args) {
		CoffieShop c1 = new CoffieShop("latte","medium","No");
		CoffieShop c2 = new CoffieShop("Expresso","medium","Yes");
		CoffieShop c3 = new CoffieShop("latte","Normal","Yes");
		c1.displayOrder();
		System.out.println();
		c2.displayOrder();
		System.out.println();
		c3.displayOrder();
	}

}
