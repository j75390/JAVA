package com.office.member;

public class MemberService {

	MemberDao memberDao = new MemberDao();

	public MemberService() {
		// 초기 학생 데이터 등록
		memberDao.insertStudent(new MemberDto("김철수", 1, 80, 75, 90));
		memberDao.insertStudent(new MemberDto("이영희", 1, 95, 88, 92));
		memberDao.insertStudent(new MemberDto("박민수", 2, 70, 65, 78));
		memberDao.insertStudent(new MemberDto("최지우", 2, 85, 90, 87));
		memberDao.insertStudent(new MemberDto("정하늘", 3, 60, 72, 68));
		memberDao.insertStudent(new MemberDto("한유진", 3, 100, 96, 94));
	}

	// 학생 점수 등록 또는 수정
	public boolean registerScore(MemberDto memberDto) {
		System.out.println("[MemberService] registerScore()");

		if (memberDto.korean < 0 || memberDto.korean > 100
				|| memberDto.english < 0 || memberDto.english > 100
				|| memberDto.math < 0 || memberDto.math > 100) {
			return false;
		}

		memberDao.insertStudent(memberDto);
		return true;
	}

	// 이름으로 학생 조회
	public MemberDto findStudent(int classNo, String name) {
		System.out.println("[MemberService] findStudent()");
		return memberDao.selectStudentByClassNoAndName(classNo, name);
	}

	// 학생 점수 삭제
	public boolean deleteScore(int classNo, String name) {
		System.out.println("[MemberService] deleteScore()");

		MemberDto selectedMemberDto = memberDao.selectStudentByClassNoAndName(classNo, name);
		if (selectedMemberDto != null) {
			memberDao.deleteStudentByClassNoAndName(classNo, name);
			return true;
		}
		return false;
	}

	// 반 전체 평균 계산
	public int getClassAverage(int classNo) {
		int totalScore = 0;
		int scoreCount = 0;

		for (String key : memberDao.selectAllStudents().keySet()) {
			MemberDto memberDto = memberDao.selectAllStudents().get(key);
			if (memberDto.classNo == classNo) {
				totalScore += memberDto.korean + memberDto.english + memberDto.math;
				scoreCount += 3;
			}
		}

		int averageScore = 0;
		if (scoreCount > 0) {
			averageScore = totalScore / scoreCount;
		}
		return averageScore;
	}

}
