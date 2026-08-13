package com.office.ex.worker;

public class Daeri {
	
	public String name = "kim Daeri";
	private int money;
//	int address; // default 접근제어자
	
	public Daeri() {
		money = 1000000;
	}
	
	public void pay() {
		System.out.println(name + "님 노고에 감사드립니다.");
		System.out.println(money + "지급완료.");
	}
	
	public void setMoney(int money, String grade) {
		if (grade.equals("CEO")) {
			this.money = money;
		}
		
	}
	
}
