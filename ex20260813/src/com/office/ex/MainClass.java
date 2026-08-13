package com.office.ex;

public class MainClass {

	public static void main(String[] args) {
		
		// 상속(Inheritance) == 인간세계의 '상속'과 동일하다.
		// ParentsClass가 ChildClass한테 상속(속성, 기능)을 할수 있어요.
		
		ParentClass childClass = new ChildClass();
		childClass.print();
		
//		ParentClass[] parentClasses = {childClass};
		
	}
	
}
