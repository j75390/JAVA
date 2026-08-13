package com.office.cal;

public class Calculator {		// 4가지 연산 한다. (+, -, *, /)
	
	CalculatorAdd calculatorAdd = new CalculatorAdd();
	CalculatorSub calculatorSub = new CalculatorSub();
	CalculatorMul calculatorMul = new CalculatorMul();
	CalculatorDiv calculatorDiv = new CalculatorDiv();
	
	void calculateAdd(int n1, int n2) {
		System.out.println("[Calculator] claculateAdd() CALLED!!");
		
//		Calculator calculatorAdd = new Calculator();
		calculatorAdd.doOperate(n1, n2);
		
	}
	
	void calculateSub(int n1, int n2) {
		System.out.println("[Calculator] claculateSub() CALLED!!");
		
//		Calculator calculatorSub = new Calculator();
		calculatorSub.doOperate(n1, n2);
		
	}
	
	void calculateMul(int n1, int n2) {
		System.out.println("[Calculator] claculateMul() CALLED!!");
		
//		Calculator calculatorMul = new Calculator();
		calculatorMul.doOperate(n1, n2);
		
	}
	
	void calculateDiv(int n1, int n2) {
		System.out.println("[Calculator] claculateDiv() CALLED!!");
		
//		Calculator calculatorDiv = new Calculator();
		calculatorDiv.doOperate(n1, n2);
		
	}

}
