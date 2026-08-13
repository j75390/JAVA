package com.office.ex.main;

import com.office.ex.System.CoolingSystem;
import com.office.ex.controller.CoolingController;

public class MainClass {

	public static void main(String[] args) {
		
		CoolingSystem coolingSystem = 
				new CoolingSystem("White");
		
		CoolingController coolingController = 
				new CoolingController(coolingSystem);

		coolingController.control();
		
	}
	
}
