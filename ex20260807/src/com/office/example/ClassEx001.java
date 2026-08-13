package com.office.example;

public class ClassEx001 {

	public static void main(String[] args) {
		
//		int num = 10;
		Cat cat1 = new Cat();		// 객체 생성 at 메모리
		
		System.out.println("cat1:" + cat1);
		System.out.println(Cat.breed);
		
		cat1.eat();
		
		Person person1 = new Person();
//		person1.walkForEng();
		
		System.out.println(person1.name);		    // 홍길동
		System.out.println(person1.regNem);		    // 1000
		System.out.println(person1.setAtrribute);	// 0
		
	}
	
}
