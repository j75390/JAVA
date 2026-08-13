package com.office.example;

import java.util.ArrayList;

public class Example005 {

	public static void main(String[] args) {
		
		// 1. 학생 등록 - 3명
		ArrayList<DWStudent> dwStudents = new ArrayList<DWStudent>();
		
		DWStudent student01 = new DWStudent("박찬호", 20);
		dwStudents.add(student01);
		
		DWStudent student02 = new DWStudent("박지성", 25);
		dwStudents.add(student02);
		
		DWStudent student03 = new DWStudent("박세리", 26);
		dwStudents.add(student03);
		
		// 박지성 학생 정보를 찾기
		for	(int i = 0; i < dwStudents.size(); i++) {
			DWStudent dwStudent = dwStudents.get(i);	// 1 ==> student01
			if(dwStudent.name.equals("박지성")) {
				System.out.println("이름: " + dwStudent.name);
				System.out.println("나이: " + dwStudent.age);
			}
			
		}
		
	}
	
}
