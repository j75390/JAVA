package com.office.example;

public class Person {
	
	// 속성
	String name;		// 멤버 변수 or 멤버 필드
	int regNem;			// 멤버 변수 or 멤버 필드
	int setAtrribute = setData();
			
	int setData() {
		name = "홍길동";
		regNem = 1000;
		
		return 0;
	}
	
	// 기능
	void walk() {
		System.out.println("걷다!");
		
//		int regNum;		// 지역 변수
		
	}
	
	void walkForEng() {
		System.out.println("walk!");
	}
	
	void run() {
		
	}
}
