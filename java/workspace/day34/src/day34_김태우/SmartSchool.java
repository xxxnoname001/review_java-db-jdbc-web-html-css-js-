package day34_김태우;

import java.util.ArrayList;
import java.util.List;

public class SmartSchool {

    public static void main(String[] args) {

    	 // =========================
        // 1단계: 학생 성적 관리
        // =========================
        System.out.println("=== [1단계] 학생 성적 관리 ===");

        List<Student> students = new ArrayList<>();

        try {
            students.add(new Student("이영희", 95, 92, 98));
            students.add(new Student("홍길동", 90, 85, 92));

            // 잘못된 점수 입력 예외 확인
            students.add(new Student("오류학생", 120, 50, 80));
        } catch (IllegalArgumentException e) {
            System.out.println("[예외 발생] " + e.getMessage());
        }

        for (Student s : students) {
            System.out.println(s);
        }

        System.out.println();

        // =========================
        // 2단계: 전화번호부 관리
        // =========================
        System.out.println("=== [2단계] 전화번호부 ===");

        PhoneBook phoneBook = new PhoneBook();

        try {
            // 연락처 추가
            phoneBook.add("홍길동", "010-1234-5678");
            System.out.println("추가 완료: 홍길동 - 010-1234-5678");

            phoneBook.add("김민수", "010-9999-8888");
            System.out.println("추가 완료: 김민수 - 010-9999-8888");

            // 중복 추가 예외
            phoneBook.add("홍길동", "010-1111-2222");
        } catch (IllegalArgumentException e) {
            System.out.println("[예외 발생] " + e.getMessage());
        }

        // 검색 기능
        try {
            String phone = phoneBook.search("홍길동");
            System.out.println("검색 결과: 홍길동 → " + phone);

            // 존재하지 않는 이름 검색
            phoneBook.search("없는사람");
        } catch (IllegalArgumentException e) {
            System.out.println("[예외 발생] " + e.getMessage());
        }

        // 전체 출력
        phoneBook.printAll();
    }
}
/*# ③ SmartSchool 클래스 (main 메소드)

다음과 같은 순서로 프로그램을 작성하시오.

# 스마트 학교 관리 시스템

---

## 1단계 : 학생 성적 관리

- 학생 2명 이상 생성
- 성적 출력
- 잘못된 점수 입력 시 예외 발생 확인

출력 예시

=== [1단계] 학생 성적 관리 ===

이름: 이영희 | 국어: 95 | 영어: 92 | 수학: 98 | 총점: 285 | 평균: 95.0 | 등급: 우수

이름: 홍길동 | 국어: 90 | 영어: 85 | 수학: 92 | 총점: 267 | 평균: 89.0 | 등급: 일반

[예외 발생] 점수는 0~100 사이여야 합니다.

---

## 2단계 : 전화번호부 관리

- 연락처 2개 이상 추가
- 중복 추가 예외 확인
- 검색 기능 확인
- 존재하지 않는 이름 검색 예외 확인
- 전체 출력

출력 예시

=== [2단계] 전화번호부 ===

추가 완료: 홍길동 - 010-1234-5678

[예외 발생] 이미 존재하는 연락처입니다.

검색 결과: 홍길동 → 010-1234-5678

[예외 발생] 존재하지 않는 연락처입니다.

--- 전체 연락처 ---

김민수 : 010-9999-8888

홍길동 : 010-1234-5678

---

# 구현 조건

- 예외는 반드시 throw 사용
- main에서는 try-catch로 처리
- Student의 평균은 반올림 처리
- printAll은 정렬하여 출력*/