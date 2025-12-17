package com.demo;

public class demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    class Car{
    	String name;
    	int price;
    	void running() {
    		System.out.println("car is running");
    		System.out.println("car name is = "+name);
    		System.out.println("car price is = "+price);
    		
    	}
    	}
    	Car c1 = new Car();
    	c1.name="creta";
    	c1.price=4000000;
    	c1.running();
    }
}

