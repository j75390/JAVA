package com.toyoffice.toy;

public class AirPlane implements IToy {

	// 걷다
	private void Walk() {
		System.out.println("[AirPlane] walk");
	}
	
	// 말하다
	private void Speach() {
		System.out.println("[AirPlane] speach!!");
	}
	
	@Override
	public void doWalk() {
		Walk();
	}
	
	@Override
	public void doSpeach() {
		Speach();
	}
	
}
