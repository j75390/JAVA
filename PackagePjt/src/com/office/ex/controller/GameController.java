package com.office.ex.controller;

import java.util.Scanner;

import com.office.ex.service.GameService;

public class GameController {

	public void execute() {
		Scanner scanner = new Scanner(System.in);
		GameService gameService = new GameService();

		System.out.print("input num: ");
		int selectNum = scanner.nextInt();
		scanner.nextLine();

		switch (selectNum) {
		case 1:
			gameService.run();
			break;

		case 2:
			gameService.stop();
			break;

		default:
			break;
		}

		scanner.close();
	}

}
