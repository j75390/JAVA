package com.office.example;

import java.util.Scanner;

public class MainClass {

	public static void main(String[] args) {
		
		/*
		 * 데이터 출력
		 */
//		int num = 10;
//		
//		System.out.println("num : " + num); 	// num : 10
//		System.out.println("num : " + num); 	// num : 10
//		
//		System.out.print("num : \t\n" + num + "\n"); 	// num : 10
//		System.out.print("num : " + num); 	// num : 10
//		
		/*
		 * 자주 쓰이는 특수문자들
		 * 1. \n : 개행
		 * 2. \t : 탭
		 * 3. \' : 작은따옴표(')
		 * 4. \" : 큰따옴표(")
		 * 5. \\ : 역슬래시(/)
		 */
		
		System.out.print("이름\t학번\n");				// 이름		학번
		System.out.print("Mr. H\t2020_000123\n");	// Mr. H	2020_000123
		System.out.print("Mr. K\t2020_000124\n");	// Mr. K	2020_000124
		
		// 어머님께서는 "밥 먹고 설거지 해놔라"라고 하셨습니다.
		System.out.print("어머님께서는 \"밥 먹고 설거지 해놔라\"라고 하셨습니다.\n");
		
		// ///////////////////////////////
		// /// 2020-08-01 ///
		/////////////////////////////////
		System.out.print("\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\n");
		System.out.print("\\\\\\2020-08-01\\\\\\\n");
		System.out.print("\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\n");
		
		
		/*
		 * 데이터 입력
		 * 데이터를 출력 System.out.println()
		 * 데이터를 입력 System.in.read()  => Scanner
		 */
		
		Scanner scanner = new Scanner(System.in);
		
		
//		String str = scanner.nextLine();				// *****
//		System.out.println("str: " + str);
		
		/*
		 * Scanner에서 제공된는 메서드들은 어떻것들이 있을까요?
		 * nextByte() 		: 정수(byte type)입력
		 * nextInt() 		: 정수(int type)입력			  *****
		 * nextLong() 		: 정수(long type)입력
		 * nextFloat() 		: 실수(float type)입력			  *****
		 * nextDouble() 	: 실수(double type)입력
		 * nextLine() 		: 문자열(String type)입력	      *****
		 * nextBoolean() 	: 논리(boolean type)입력
		 */
		
		Byte byteNum = scanner.nextByte();
		System.out.println("byteNum: " + byteNum);
		
		int intNum = scanner.nextInt();					// *****
		System.out.println("intNum: " + intNum);
		
		long longNum = scanner.nextLong();
		System.out.println("longNum: " + longNum);
		
		float floatNum = scanner.nextFloat();			// *****
		System.out.println("floatNum: " + floatNum);
		
		boolean booleanData = scanner.nextBoolean();
		System.out.println("booleanData: " + booleanData);
		
		scanner.close();  // Scanner를 사용한 후에는 반드시 close() 메서드를 호출하여 리소스를 해제해야 함.
		
		/*
		 * scanner.close(); 구문을 코딩하지 않으면 어떻게 되나요?
		 * close() 메서드를 호출하지 않으면 Scanner 객체가 사용한 리소스가 해제되지 않아
		 * 메모리 누수(memory leak)가 발생할 수 있습니다.
		 */
		
		
	}
	
}
