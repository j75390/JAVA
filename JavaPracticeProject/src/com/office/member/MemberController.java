package com.office.member;

import java.util.Scanner;

import com.office.oddeven.ScoreService;
import com.office.score.OddEven;

public class MemberController {

	final int STUDENT = 1;
	final int TEACHER = 2;
	final int SYSTEM_OUT = 99;

	Scanner scanner = new Scanner(System.in);
	MemberService memberService = new MemberService();
	OddEven oddEven = new OddEven();

	public void execute() {
		System.out.println("[MemberController] execute()");
		boolean systemFlag = true;

		while (systemFlag) {
			System.out.println("\n=== 학급 점수 서비스 ===");
			System.out.println("1. 학생");
			System.out.println("2. 선생님");
			System.out.println("99. 종료");

			int selectedMenuNumber = inputNumber("메뉴 선택: ");

			switch (selectedMenuNumber) {
			case STUDENT:
				studentMenu();
				break;
			case TEACHER:
				teacherMenu();
				break;
			case SYSTEM_OUT:
				systemFlag = false;
				System.out.println("프로그램을 종료합니다.");
				break;
			default:
				System.out.println("메뉴 번호를 확인하세요.");
				break;
			}
		}

		scanner.close();
	}

	public void studentMenu() {
		int classNo = inputNumber("반을 입력하세요: ");
		System.out.print("학생 이름을 입력하세요: ");
		String name = scanner.nextLine();
		MemberDto memberDto = memberService.findStudent(classNo, name);

		if (memberDto == null) {
			System.out.println("등록된 점수가 없습니다.");
			return;
		}

		boolean studentFlag = true;
		while (studentFlag) {
			System.out.println("\n1. 내 점수 보기");
			System.out.println("2. 홀짝 게임");
			System.out.println("0. 뒤로 가기");
			int selectedMenuNumber = inputNumber("메뉴 선택: ");

			switch (selectedMenuNumber) {
			case 1:
				printScore(memberDto);
				System.out.println(memberDto.classNo + "반 평균: "
						+ memberService.getClassAverage(memberDto.classNo));
				break;
			case 2:
				playOddEven();
				break;
			case 0:
				studentFlag = false;
				break;
			default:
				System.out.println("메뉴 번호를 확인하세요.");
				break;
			}
		}
	}

	public void teacherMenu() {
		boolean teacherFlag = true;

		while (teacherFlag) {
			System.out.println("\n1. 학생 점수 등록 또는 수정");
			System.out.println("2. 학생 점수 삭제");
			System.out.println("3. 전체 학생 점수 보기");
			System.out.println("0. 뒤로 가기");
			int selectedMenuNumber = inputNumber("메뉴 선택: ");

			switch (selectedMenuNumber) {
			case 1:
				registerScore();
				break;
			case 2:
				deleteScore();
				break;
			case 3:
				printAllScores();
				break;
			case 0:
				teacherFlag = false;
				break;
			default:
				System.out.println("메뉴 번호를 확인하세요.");
				break;
			}
		}
	}

	public void registerScore() {
		int classNo = inputNumber("반: ");
		System.out.print("학생 이름: ");
		String name = scanner.nextLine();
		int korean = inputNumber("국어 점수: ");
		int english = inputNumber("영어 점수: ");
		int math = inputNumber("수학 점수: ");

		MemberDto memberDto = new MemberDto(name, classNo, korean, english, math);
		if (memberService.registerScore(memberDto)) {
			System.out.println("점수가 저장되었습니다.");
		} else {
			System.out.println("점수는 0부터 100까지 입력하세요.");
		}
	}

	public void deleteScore() {
		int classNo = inputNumber("반: ");
		System.out.print("삭제할 학생 이름: ");
		String name = scanner.nextLine();

		if (memberService.deleteScore(classNo, name)) {
			System.out.println("학생 점수가 삭제되었습니다.");
		} else {
			System.out.println("등록된 학생이 없습니다.");
		}
	}

	public void printAllScores() {
		if (memberService.memberDao.selectAllStudents().size() == 0) {
			System.out.println("등록된 점수가 없습니다.");
			return;
		}

		for (String key : memberService.memberDao.selectAllStudents().keySet()) {
			MemberDto memberDto = memberService.memberDao.selectAllStudents().get(key);
			printScore(memberDto);
		}
	}

	public void printScore(MemberDto memberDto) {
		int[] scores = { memberDto.korean, memberDto.english, memberDto.math };
		int totalScore = ScoreService.getTotalScore(scores);
		int averageScore = ScoreService.getAverageScore(scores);

		System.out.println("\n반: " + memberDto.classNo + "반");
		System.out.println("이름: " + memberDto.name);
		System.out.println("국어: " + memberDto.korean);
		System.out.println("영어: " + memberDto.english);
		System.out.println("수학: " + memberDto.math);
		System.out.println("총점: " + totalScore);
		System.out.println("평균: " + averageScore);
	}

	public void playOddEven() {
		System.out.print("홀수 또는 짝수를 입력하세요: ");
		String selectedOddEven = scanner.nextLine();

		if (!selectedOddEven.equals("홀수") && !selectedOddEven.equals("짝수")) {
			System.out.println("홀수 또는 짝수만 입력하세요.");
			return;
		}

		int number = oddEven.createNumber();
		System.out.println("컴퓨터 숫자: " + number);

		if (oddEven.play(selectedOddEven, number)) {
			System.out.println("정답입니다!");
		} else {
			System.out.println("틀렸습니다. 정답은 " + oddEven.checkOddEven(number) + "입니다.");
		}
	}

	public int inputNumber(String message) {
		while (true) {
			System.out.print(message);
			try {
				int number = Integer.parseInt(scanner.nextLine());
				return number;
			} catch (NumberFormatException e) {
				System.out.println("숫자를 입력하세요.");
			}
		}
	}

}
