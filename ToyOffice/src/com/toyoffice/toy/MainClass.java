package com.toyoffice.toy;

public class MainClass {

	public static void main(String[] args) {
		
		IToy teddybear = new Teddybear();	// Teddybear 객체 생성
		teddybear.doWalk();		// 걷다
		teddybear.doSpeach();	// 말하다
		
		IToy robot = new Robot();	// Robot 객체 생성
		robot.doWalk();		// 걷다
		robot.doSpeach();	// 말하다
		
		IToy airplane = new AirPlane();	// AirPlane 객체 생성
		airplane.doWalk();		// 걷다
		airplane.doSpeach();	// 말하다
		
		IToy[] iToys = {teddybear, robot};	// IToy 배열 생성
		for (int i = 0; i < iToys.length; i++) {
			iToys[i].doWalk();		// 걷다
		}
		
	}
	
}
