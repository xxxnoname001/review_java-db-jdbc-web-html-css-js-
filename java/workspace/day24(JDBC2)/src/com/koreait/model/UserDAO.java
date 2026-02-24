package com.koreait.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//사용자 데이터를 메모리에 저장하고 조회하는 기능
//List<UserDTO>를 사용하여 정보를 저장

//UserDAO 클래스는 메모리에 사용자 정보를 저장하고 회원가입/로그인 시 조회
public class UserDAO {
	// ArrayList 객체 userList 생성
	private List<UserDTO> userList = new ArrayList<>();
	private Scanner sc = new Scanner(System.in);

	// 회원가입 메소드
	public List<UserDTO> join(UserDTO userDTO) {
		System.out.println("아이디입력 : ");
		userDTO.setId(sc.nextLine());
		for (UserDTO u : userList) {
			if (u.getId().equals(userDTO.getId())) {
				return userList; // 리스트에 저장된 아이디와 지금 회원가입하려는 아이디가 같다 => 중복된 아이디를 의미
			}
		}
		System.out.println("비밀번호 입력 : ");
		userDTO.setPw(sc.nextLine());
		System.out.println("이름 입력 : ");
		userDTO.setName(sc.nextLine());
		System.out.println("나이 입력 : ");
		userDTO.setAge(sc.nextInt());
		sc.nextLine();
		userList.add(userDTO);
		return userList; // 성공
	}
//이 밑의 메소드는 전부 과제임 일반메소드로도 가능하고, Stream API로도 작성이 가능함
	// 로그인 메소드
	 public boolean login(String id, String pw) {
	      for(UserDTO u : userList) {
	         if(u.getId().equals(id) && u.getPw().equals(pw)) {
	            return true;
	         }
	      }
	      return false;
	   }

	   public boolean loginStream(String id, String pw) {
	      return userList.stream().anyMatch(u -> u.getId().equals(id) && u.getPw().equals(pw));
	      //stream() : 리스트를 스트림으로 변환
	      //anyMatch() : 조건 만족하는게 하나라도 있으면 true
	   }
	   
	   
	   
	   
	   
	   
//여기부터 그냥 스트림으로 쓰는 예시만 보여주시며 후루룩 지나감	   
	   // 아이디 중복확인 메소드
	   public boolean checkIdStream(String id) {
	      return userList.stream().anyMatch(u -> u.getId().equals(id));
	   }

	   // 비밀번호 찾기 메소드(기존비밀번호 일치 시에만 새로운 비밀번호로 변경되도록)
	   public boolean changePwStream(String id, String oriPw, String newPw) {
	      // 리스트를 스트림변환
	      return userList.stream().filter(u -> u.getId().equals(id) && u.getPw().equals(oriPw)) // id와 기존 비밀번호가 같은 유저만 필터링
	            .findFirst() // 조건에 맞는 첫번째 유저 찾기
	            .map(u -> { // 있으면 비밀번호 변경하고 true반환
	               u.setPw(newPw);
	               return true;
	            }).orElse(false); // 없으면 false 반환
	   }

	   // 회원 1명 조회 메소드
	   public UserDTO findUserStream(String id) {
	      return userList.stream().filter(u -> u.getId().equals(id)).findFirst().orElse(null);
	   }

	   // 모든 회원 조회 메소드
	   public List<UserDTO> findAll() {
	      return userList;
	   }

	   
	   
	   
	   
	   
	   
//일반과 스트림 둘다보여주심 스트림으로 작성시 removeIf라는 메소드 사용하심
	   // 회원 탈퇴 메소드(아이디, 비밀번호, 이름 일치시에만 삭제 되도록)
	   public boolean deleteUser(String id, String pw, String name) {
		      for (int i = 0; i < userList.size(); i++) {
		         UserDTO u = userList.get(i);
		         if (u.getId().equals(id) && u.getPw().equals(pw) && u.getName().equals(name)) {
		            userList.remove(i);
		            return true;
		         }
		      }
		      return false;
		   }

		   public boolean deleteUserStream(String id, String pw, String name) {
		      return userList.removeIf(u -> u.getId().equals(id) && u.getPw().equals(pw) && u.getName().equals(name));
		      // removeIf : 조건에 맞는 회원이 있으면 삭제하고 true, 없으면 false 리턴

		   }

	   
	   //스트림 안된면 일반메소드로 기능만 똑같이 되게 구현하면 됨
	}
