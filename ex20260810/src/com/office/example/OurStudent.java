package com.office.example;

public class OurStudent {

	// 속성 ?
	int grade = 1;					// 학년
	int classNo;					// 반번호
	int studentNo;					// 개인번호
	String studentName;				// 학생이름
	boolean absence = false;		// 휴학구분
	
	// 생성자 ?
//	public OurStudent(){			// 디폴트 생성자.
//		
//	}
	
	public OurStudent() {
		
	}
	
	// 생성자 오버로딩 ==> 절대로 필수인 속성 초기화를 놓지는 오류를 피할 수 있다.
	public OurStudent(
			int grade,
			int classNo,
			int studentNo,
			String studentName,
			boolean absence) {		// 디폴트 생성자.
		this.grade = grade;
		this.classNo = classNo;
		this.studentNo = studentNo;
		this.studentName = studentName;
		this.absence = absence;
		
		
	}
	
	public OurStudent(
			int grade,
			int classNo,
			int studentNo,
			String studentName) {
		this.grade = grade;
		this.classNo = classNo;
		this.studentNo = studentNo;
		this.studentName = studentName;
		
	}
	
	public OurStudent(
			int classNo,
			int studentNo,
			String studentName) {
		
		this.classNo = classNo;
		this.studentNo = studentNo;
		this.studentName = studentName;
		
	}
	
	public OurStudent(
			int studentNo,
			String studentName) {
		
		this.studentNo = studentNo;
		this.studentName = studentName;
		
	}
	
	// 메소드 ?
	public void printInfo() {
		System.out.println("Grade : " + grade);
		System.out.println("Class No : " + classNo);
		System.out.println("Student No : " + studentNo);
		System.out.println("Student Name : " + studentName);
		System.out.println("Absence : " + absence);
	}
	
}
