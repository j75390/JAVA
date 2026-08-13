package com.office.member;

import java.util.HashMap;

public class MemberDao {

	HashMap<String, MemberDto> studentDB = new HashMap<String, MemberDto>();

	public void insertStudent(MemberDto memberDto) {
		System.out.println("[MemberDao] insertStudent()");
		studentDB.put(memberDto.classNo + "_" + memberDto.name, memberDto);
	}

	public MemberDto selectStudentByClassNoAndName(int classNo, String name) {
		System.out.println("[MemberDao] selectStudentByClassNoAndName()");
		return studentDB.get(classNo + "_" + name);
	}

	public void deleteStudentByClassNoAndName(int classNo, String name) {
		System.out.println("[MemberDao] deleteStudentByClassNoAndName()");
		studentDB.remove(classNo + "_" + name);
	}

	public HashMap<String, MemberDto> selectAllStudents() {
		return studentDB;
	}

}
