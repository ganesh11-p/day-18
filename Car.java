package com.codegnan.OOP;

public class Car {
	String brand;
	String model;
	int year;
	
	public Car(String brand, String model, int year) {
		super();
		this.brand = brand;
		this.model = model;
		this.year = year;
	}
	public Car(Car anotherCar) {
		this.brand = anotherCar.brand;
		this.model = anotherCar.model;
		this.year = anotherCar.year;
	}
	
	public Car() {
		
	}
	public void displayCarDetails() {
		System.out.println("Car brand "+brand);
		System.out.println("Car model "+model);
		System.out.println("Car year "+year);
	}
	public static void main(String[] args) {
		
		Car parameterConstructor = new Car("Tesla","Cybertruck",2024);
		parameterConstructor.displayCarDetails();
		
		System.out.println();
		System.out.println("copy constructor:");
        Car copyCar = new Car(parameterConstructor);
        copyCar.displayCarDetails();
	}

}
