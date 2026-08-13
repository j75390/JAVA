package com.office.cal;

import java.util.Scanner;

public class MainCalss {

	public static void main(String[] args) {
		
		Calculator calculator = new Calculator();
		
		boolean flag = true;
		Scanner scanner = new Scanner(System.in);
		
		while(flag) {
			System.out.println("1.덧셈 	2.뺄셈	 3.곱셈	 4.나눗셈   99.시스템종료");
			
			
			int userSelectedMenuNunber = scanner.nextInt();
			
			int n1 = scanner.nextInt();
			int n2 = scanner.nextInt();
			
			switch(userSelectedMenuNunber) {
			case 1:
				calculator.calculateAdd(n1, n2);
				break;
				
			case 2:
				calculator.calculateSub(n1, n2);
				break;
				
			case 3:
				calculator.calculateMul(n1, n2);
				break;
				
			case 4:
				calculator.calculateDiv(n1, n2);
				break;
				
			case 99:
				System.out.println("Say Gooooooooooooooo bye");
				flag = false;
				break;
			}
			
		}
		
		scanner.close();
		
	}
	
}
