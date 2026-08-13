package com.office.ex.multiargs;

public class Score {
	
	// 학생들의 시험점수를 출력
	// 총점 & 평점
	
	/*
	// 오버로딩(Overloading) : 메소드 이름은 같지만 매개변수의 개수나 타입이 다른 경우
	// 학생 3명
	public void printStudentsTotalAndAverageScore(
			int score1, 
			int score2, 
			int score3) {
		int totalScore = score1 + score2 + score3;
		System.out.println("총점 : " + totalScore);
		
		float averageScore = totalScore / 3;
		System.out.println("평균 : " + averageScore);
		
	}
	
	// 학생 4명
	public void printStudentsTotalAndAverageScore(
			int score1, 
			int score2, 
			int score3,
			int score4) {
		int totalScore = score1 + score2 + score3 + score4;
		System.out.println("총점 : " + totalScore);
		
		float averageScore = totalScore / 4;
		System.out.println("평균 : " + averageScore);

	}
	
	// 학생 5명
	public void printStudentsTotalAndAverageScore(
			int score1, 
			int score2, 
			int score3,
			int score4,
			int score5) {
		int totalScore = score1 + score2 + score3 + score4 + score5;
		System.out.println("총점 : " + totalScore);
		
		float averageScore = totalScore / 5;
		System.out.println("평균 : " + averageScore);
	*/
		
	// 가변인자(Variable Arguments) : 매개변수의 개수가 정해지지 않은 경우	
	public void printStudentsTotalAndAverageScore(int classNo, int... scores) {
		
//		int totalScore = getTotalScore(scores);
//		for (int i = 0; i < scores.length; i++) {
//			totalScore += scores[i];
//		}
		
		System.out.println(classNo + "반 총점 : " + TotalAverage.getTotalScore(scores));
		// 100		-> 3반 총점: 100
		
//		float averageScore = 0.0f;
//		if (scores.length > 0) {
//			averageScore = totalScore / scores.length;
//		}
		
		System.out.println(classNo + "반 평균 : " + TotalAverage.getAverageScore(scores));
		// 80.0		-> 3반 평점: 80
		
	}
	
	
	
	
}
