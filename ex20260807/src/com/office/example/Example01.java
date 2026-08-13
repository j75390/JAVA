package com.office.example;

import java.util.Arrays;

public class Example01 {
	
	public static void main(String[] args) {
		
		Cat cat = new Cat();
		
		Cat.breed = "페르시안 고양이";
		cat.color = "흰색";
		
		System.out.println("cat.breed: " + Cat.breed);
		System.out.println("cat.color: " + cat.color);
		System.out.println("cat.age: " + cat.age);
		
		cat.eat();
		
//		cat.earStatic();
		
		Cat.earStatic();
		
		int[] nums = {10, 20, 30};
		// Arrays arrays = new Arrays(); 	// Arrays 클래스는 인스턴스를 생성할 수 없음
		// arrays.toString(); 				// 메서드를 사용하여 배열을 문자열로 변환
		System.out.println(Arrays.toString(nums));
		
		Cat.breed = "^^";
	}

}
