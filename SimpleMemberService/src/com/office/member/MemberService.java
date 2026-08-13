package com.office.member;

public class MemberService {

	MemberDao memberDao = new MemberDao();
   // sign-up
   public void doSignUp(MemberDto memberDto) {
      System.out.println("[MemberService] doSignUp()");
      
      // 회원가입 진행
//      MemberDao memberDao = new MemberDao();
      memberDao.insertMember(memberDto);
      
   }

   public void doSignIn(MemberDto memberDto) {   // id, pw
      System.out.println("[MemberService] doSignIn()");
      
//      MemberDao memberDao = new MemberDao();
      MemberDto selectedMemberDto = memberDao.selectMemberByMemId(memberDto.memId);
      
      if (selectedMemberDto != null) {
         // 존재하는 ID
         if (memberDto.memPw.equals(selectedMemberDto.memPw)) {
            System.out.println("SIGN-IN SUCCESS!!");
         } else {
            System.out.println("Sorry. SIGN-IN FAIL!!");
         }
         
      } else {
         // 존재하지 않은 ID
         System.out.println("Sorry. SIGN-IN FAIL!!");
      }
      
   }
   
   public void doModify(MemberDto memberDto) {
	  System.out.println("[MemberService] doModify()");
	  
	  MemberDto selectedMemberDto = memberDao.selectMemberByMemId(memberDto.memId);
	  
	  if (selectedMemberDto != null) {
		 // 존재하는 ID
		 memberDao.updateMember(memberDto);
		 System.out.println("MODIFY SUCCESS!!");
	  } else {
		 // 존재하지 않은 ID
		 System.out.println("Sorry. MODIFY FAIL!!");
	  }
   }

   public void doDelete(MemberDto memberDto) {
	  System.out.println("[MemberService] doDelete()");
	  
	  MemberDto selectedMemberDto = memberDao.selectMemberByMemId(memberDto.memId);
	  
	  if (selectedMemberDto != null) {
		 // 존재하는 ID
		 // memberDao.deleteMember(memberDto.memId);
		 System.out.println("DELETE SUCCESS!!");
	  } else {
		 // 존재하지 않은 ID
		 System.out.println("Sorry. DELETE FAIL!!");
	  }
	
   }
}

	//정보수정(메일 수정 가능) 코드
	// 1. memberDao.selectMemberByMemId(memberDto.memId)로 회원 정보 조회
	// 2. 조회된 회원 정보가 null이 아니면, memberDao.updateMember(memberDto)로 회원 정보 수정