package com.office.ex;

import java.util.Scanner;

public class MainClass {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		// id, pw == 1
		/*
		System.out.println("Enter ID & PW");
		String id = scanner.nextLine();
		String pw = scanner.nextLine();
		
		Service service = new Service();
		service.doAutentication(1, new AutenticationDto(id, pw, null));
		*/
		
		// id, pw, mail == 2
		/*
		System.out.println("Enter ID & PW & MAIL");
		String id = scanner.nextLine();
		String pw = scanner.nextLine();
		String mail = scanner.nextLine();
		
		Service service = new Service();
		service.doAutentication(1, new AutenticationDto(id, pw, mail));
		*/
		
		Service service = new Service();
		
		// 1 ID, PW
		/*
		System.out.println("Enter ID & PW");
		String id = scanner.nextLine();
		String pw = scanner.nextLine();
		
		Service service = new Service();
		service.doAutentication(
				new AutenticationByIdPw(), 
				new AutenticationDto(id, pw, null));
		*/
		
		// 2 ID, PW, MAIL
		System.out.println("Enter ID & PW");
		String id = scanner.nextLine();
		String pw = scanner.nextLine();
		String mail = scanner.nextLine();
		
//		Service service = new Service();
		service.doAutentication(
				new AutenticationByIdPw(), 
				new AutenticationDto(id, pw, mail));
		
		
		scanner.close();
		
	}
	
}
