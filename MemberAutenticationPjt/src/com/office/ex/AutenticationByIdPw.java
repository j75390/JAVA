package com.office.ex;

public class AutenticationByIdPw implements IAutentication {

	@Override
	public void autentication(AutenticationDto autenticationDto) {
		
		// gildong, 1234 이면 인증 완료
		if (autenticationDto.getId().equals("gildong") 
				&& 
				autenticationDto.getPw().equals("1234")) {
			System.out.println("authentication SUCCESS!!");
			
		} else {
			System.out.println("authentication FAIL!!");
			
		}
		
	}
	
}
