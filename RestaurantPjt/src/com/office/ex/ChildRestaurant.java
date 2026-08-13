package com.office.ex;

import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

public class ChildRestaurant 
					extends PapaRestaurant 
					implements IPapaRestaurant {

	static final int PAPA = 1;		// 아빠가 만든 볶음밥
	static final int ME   = 2;		// 아들이 만든 볶음밥
	
//	@Override
	public void makeBokkeumbap(int family) {
		
		List<String> arrayList = new ArrayList<String>();
		
		List<String> vector = new Vector<String>();
		
		ArrayList<List<String>> list = new ArrayList<List<String>>();
		list.add(arrayList);
		list.add(vector);
		
		arrayList.add("");
		vector.add("");
		
//		super.makeBokkeumbap();		// 부모 클래스를 호출하여 부모 클래스의 메서드를 실행한다.
		
		switch(family) {
		case PAPA:
			super.makeBokkeumbap();		// 부모 클래스의 메서드를 호출하여 부모 클래스의 볶음밥을 만든다.
			break;
			
		case ME:
			System.out.println("[ChildRestaurant] makeBokkeumbap()");
			break;
		}
	}

	@Override
	public int makeTangsuyuk() {
		System.out.println("[ChildRestaurant] makeTangsuyuk()");
		
		return 0;
	}
	
	/*
//	@Override		// 오버라이딩 - 부모 클래스의 메서드를 재정의(덮어쓰기) 한다는 의미
	public void makeBokkeumbap() {
		System.out.println("[ChildRestaurant] makeBokkeumbap()");
	*/
		
}
