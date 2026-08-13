package com.office.example;

public class Example002 {

	public static void main(String[] args) {
		
		// 1번째 학생
		// 1학년, 1반, 5번, "박찬호", false
//		OurStudent ourstudent01 = new OurStudent();
//		ourstudent01.grade = 1;
//		ourstudent01.classNo = 1;
//		ourstudent01.studentNo = 5;
//		ourstudent01.studentName = "박찬호";
//		ourstudent01.absence = false;
		
//		ourstudent01.printInfo();
		
//		OurStudent ourstudent01 = new OurStudent(1, 1, 5, "박찬호", false);
//		ourstudent01.printInfo();
//		
//		OurStudent ourstudent02 = new OurStudent(1, 2, 5, "박지성", false);
//		ourstudent02.printInfo();
		
		OurStudent ourstudent01 = new OurStudent(1, 5, "박찬호");
		ourstudent01.printInfo();
		
		OurStudent ourstudent02 = new OurStudent(2, 5, "박지성");
		ourstudent02.printInfo();
		
		// 박세리 학생 2학견 전학
		OurStudent ourstudent03 = new OurStudent(2, 5, 10, "박세리");
		ourstudent03.printInfo();
		
//		OurStudent ourstudent04 = new OurStudent();
		
		
	}
	
}
