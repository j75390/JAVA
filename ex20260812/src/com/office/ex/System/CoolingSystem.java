package com.office.ex.System;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CoolingSystem {
	
	private boolean power;				// 전원(외부 접근 불가)
	private int targetTemperature;		// 온도(외부 접근 불가)
	private String dateOfManufacture;	// 제조일(외부 접근 불가)
	private String color;			// 색상(외부 접근 불가)
	
	public CoolingSystem(String color) {
		
		power = false;
		targetTemperature = 18;
		dateOfManufacture = getSystemDateTime();
		this.color = color;
	}
	
	// 기능(메서드)
	// 에어컨의 전체 정보를 출력하는 메서드
	public void printSystemInformation() {
		
		System.out.println("====== SystemInformation ======");
		System.out.println("Power: " + isPower());
		System.out.println("TargetTemperature: " + getTargetTemperature());
		System.out.println("DateOfManufacture: " + getDateOfManufacture());
		System.out.println("Color: " + getColor());
		System.out.println("===============================");
	}
	
	/*
	// name convention
	// 조회 = get(getter)
	public int getTargetTemperature() {
		return this.targetTemperature;
	}
	
	// 설정 = set(setter)
	public void setTargetTemperature(int targetTemperature) {
		this.targetTemperature = targetTemperature;
	}
	*/
	
	
	public boolean isPower() {
		return power;
	}

	public void setPower(boolean power) {
		this.power = power;
	}

	public int getTargetTemperature() {
		return targetTemperature;
	}

	public void setTargetTemperature(int targetTemperature) {
		
		if (!power) power = true;	// 전원이 꺼져있으면 켜기
		
		if (targetTemperature < 18) {
			targetTemperature = 18;
			
		} else if (targetTemperature > 30) {
			targetTemperature = 30;
		}
		
		this.targetTemperature = targetTemperature;
	}
	
	
	public String getDateOfManufacture() {
		return dateOfManufacture;
	}


//	public void setDateOfManufacture(String dateOfManufacture) {
//		this.dateOfManufacture = dateOfManufacture;
//	}


	public String getColor() {
		return color;
	}


//	public void setColor(String color) {
//		this.color = color;
//	}


	// 현재 시스템 날짜, 시간 구하기 메서드
	private String getSystemDateTime() {
		
		LocalDateTime now = 
				LocalDateTime.now();		// 현재 시스템 날짜와 시간 구하기
		String dateTime = 
				now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));	// 날짜와 시간을 형식 맞춤
		
		return dateTime;
		
	}
	
}
