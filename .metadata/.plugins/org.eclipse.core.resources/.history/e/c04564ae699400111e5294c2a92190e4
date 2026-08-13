package com.office.example;

public class Car {

	// 멤버 필드
	int length; 		// 길이
	int price; 			// 가격
	int displacement; 	// 배기량
	
	// 생성자
	public Car() {
		System.out.println("--- Default Constructor ---");
		
	}
	
	// 생성자 오버로딩
	public Car(int length, int price, int displacement) {
		this.length = length;
		this.price = price;
		this.displacement = displacement;
		
	}
	
	// 메서드
	public void goForward() {
		System.out.println("goForward() CALLED!!");
		
	}
	
	// 메서드 오버로딩
	public void goForward(int speed) {
		System.out.println(speed + "Km/h goForward() CALLED!!");
		
	}
	
	public void goBack() {
		System.out.println("goBack() CALLED!!");
		
	}
	
	public void doStop() {
		System.out.println("doStop() CALLED!!");
		
	}
	
	public void testDrive() {
		goForward();
		goBack();
		doStop();
	}

	public void printCarSpec(String language) {
		if (language.equals("kor")) {
			printCarSpecForKor();
		} else {
			printCarSpecForEng();
		}
	}
	
	// 다국어(kor || eng)
	private void printCarSpecForKor() {
			System.out.println("길이: " + this.length);
			System.out.println("가격: " + this.price);
			System.out.println("배기량: " + this.displacement);
	}
	
	private void printCarSpecForEng() {
			System.out.println("Length: " + this.length);
			System.out.println("Price: " + this.price);
			System.out.println("Displacement: " + this.displacement);
	}
	
	// 거리 = 시간 * 속도
	// printDistance()
	public float getDistane(int hour, int speed) {
		// System.out.println("이동거리: " + hour * speed + "Km/h");
		float distance = hour * (float) speed;
		
		return distance;
		
	}
	
}
