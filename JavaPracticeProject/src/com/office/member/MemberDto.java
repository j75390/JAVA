package com.office.member;

// 학생 한 명의 이름과 점수를 저장하는 DTO
public class MemberDto {

	String name;
	int classNo;
	int korean;
	int english;
	int math;

	public MemberDto(String name, int classNo, int korean, int english, int math) {
		this.name = name;
		this.classNo = classNo;
		this.korean = korean;
		this.english = english;
		this.math = math;
	}

}
