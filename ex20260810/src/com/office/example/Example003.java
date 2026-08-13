package com.office.example;

public class Example003 {

	public static void main(String[] args) {
		
		Car car01 = new Car(500, 1000, 2000);
//		car01.goForward();
//		car01.goBack();
//		car01.doStop();
		
		car01.testDrive();
		
//		System.out.println(car01.length);
//		System.out.println(car01.price);
//		System.out.println(car01.displacement);
		
		car01.printCarSpec("eng");
		
		car01.goForward(100);
		
		float result =car01.getDistane(2, 30);
		System.out.println("이동거리: " + result);
		
	}
	
}
