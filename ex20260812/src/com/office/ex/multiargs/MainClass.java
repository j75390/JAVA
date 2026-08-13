package com.office.ex.multiargs;

public class MainClass {

	public static void main(String[] args) {
		
		Score score = new Score();
//		score.printStudentsTotalAndAverageScore();
//		score.printStudentsTotalAndAverageScore(80, 90, 100);
//		score.printStudentsTotalAndAverageScore(80, 90, 100, 80);
//		score.printStudentsTotalAndAverageScore(80, 90, 100, 80, 80);
		
		score.printStudentsTotalAndAverageScore(3, 80, 90, 100);
		
		// 길동이가 사용하고 싶다. 총합 과 평균
		/*
		Score score2 = new Score();
		int[] scores = {10, 20, 30};
		score2.getTotalScore(scores);		// 총합
		score2.getAverageScore(scores);		// 평균
		*/
		
		int[] scores = {10, 20, 30};
		TotalAverage.getTotalScore(scores);		// 총합
		TotalAverage.getAverageScore(scores);		// 평균
		
		
	}
	
}
