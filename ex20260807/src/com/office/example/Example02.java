package com.office.example;

public class Example02 {

	// 멤버 필드
	String name = "홍길동";
	
	public static void main(String[] args) {
		
		Example02 example = new Example02();
		
		System.out.println("name: " + example.name);
		
//		System.out.println(this.name); // 오류 발생: static context에서 non-static 멤버에 접근할 수 없음
		
	}
	
}
