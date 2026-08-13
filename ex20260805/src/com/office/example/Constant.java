package com.office.example;

public class Constant {

	public static void main(String[] args) {
		
		int num1 = 10;			// 변수 선언 및 초기화
		final int NUM2 = 20;	// 상수 선언 및 초기화
		
		System.out.println("num1 : " + num1);		// 10
		System.out.println("NUM2 : " + NUM2);		// 20
		
		num1 = 100;
//		NUM2 = 200;				// 상수는 값을 변경할 수 없음
		
		/*
		 * java에서는 딱 한번은 초기화 할수 있어요.
		 */
		
//		final int NUM3;			// 상수 선언
		
//		NUM3 = 300;				// 상수 초기화
		
//		NUM3 = 3000;			// 상수는 값을 변경할 수 없음
		
		/*
		 * 대문자(ctrl + shift + x) <-> 소문자(ctrl + shift + y)
		 */
		final int PENCIL_PRICE = 1000;
		final float STUDENT_HEIGHT = 175.5f;
		final char GRADE = 'A';
		final String COUNTRY = "Korea";
		
		System.out.printf("PENCIL_PRICE: %d원 \n", PENCIL_PRICE);
		System.out.printf("STUDENT_HEIGHT: %.1fcm \n", STUDENT_HEIGHT);
		System.out.printf("GRADE: %c등급 \n", GRADE);
		System.out.printf("COUNTRY: %s \n", COUNTRY);
		
	}
	
}
