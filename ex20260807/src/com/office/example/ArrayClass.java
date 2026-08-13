package com.office.example;

import java.util.Arrays;

public class ArrayClass {
	
	public static void main(String[] args) {
		
		int[] nums = new int[5];
		System.out.println("nums[0]: " + nums[0]);
		System.out.println("nums[1]: " + nums[1]);
		System.out.println("nums[2]: " + nums[3]);
		
		for (int num : nums) {
			System.out.println("num: " + num);
		}
		
		float[] floats = new float[3];
		for (float f : floats) {
			System.out.println("f: " + f);
		}
		
		boolean[] flags = new boolean[3];
		for (boolean b : flags) {
			System.out.println("b: " + b);
		}
		
		// 배열 복사
		int number1 = 10;
		int number2 = 20;
		
		System.out.println("number1: " + number1);		// 10
		System.out.println("number2: " + number2);		// 20
		
		number2 = number1;
		System.out.println("number2: " + number2);		// 10
		
		int[] numbers1 = {10, 20, 30};					// [10  20  30]
		int[] numbers2 = {100, 200, 300};				// [100  200  300]
		
		System.out.println("numbers1: " + Arrays.toString(numbers1));	// [10  20  30]
		System.out.println("numbers2: " + Arrays.toString(numbers2));	// [100  200  300]
		
		numbers2 = numbers1;
		System.out.println("numbers2: " + Arrays.toString(numbers2));	// [10  20  30]
		System.out.println("numbers1 ADDR: " + numbers1);
		System.out.println("numbers2 ADDR: " + numbers2);
		
		// 배열 삭제
		int[] scores = {80, 90, 100};
		System.out.println("scores: " + Arrays.toString(scores));	// [80,  90,  100]
		System.out.println(scores);			// 메모리 주소
		
		scores = null;						// {80, 90, 100} 회수 by GC    0.001
//		System.gc();						// GC 강제 호출
		
		System.out.println(scores);			// null
		
		
	}

}
