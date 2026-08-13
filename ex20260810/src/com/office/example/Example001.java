package com.office.example;

public class Example001 {

	public static void main(String[] args) {

		/*
		 * 객체 초기화
		 * 클래스에서 생성된 객체의 초기화를 담당하는 메서드를 생성자라고 합니다.
		 */
		
		Student student01 = new Student("홍길동", 1, 20, "computer");
		student01.printInfo();
		
		Student student02 = new Student("박찬호", 2, 21, "music");
		student02.printInfo();
		
		Student student03 = new Student("박세리", 3, 20, "sport");
		student03.printInfo();
		
		new Student("홍길동", 1, 20, "computer");
		
	}
	
}
