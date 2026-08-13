package com.office.ex;

public class Singleton {

	private static Singleton singleton;
	private int count = 0;
	
//	private MemberService memberService = new MemberService();
//	private MemberDao memberDao = new MemberDao();
	
	private Singleton() {}
	
	public static Singleton getInstance() {
		if(singleton == null) {
			singleton = new Singleton();
		}
		
		return singleton;
	}
	
	public void increseCount() {
		count++;
	}
	
	public int getCount() {
		return count;
	}
	
}
