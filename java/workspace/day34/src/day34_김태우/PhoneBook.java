package day34_김태우;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PhoneBook {
    // 자료구조: HashMap
    private Map<String, String> phoneMap = new HashMap<>();

    /**
     * 1) 연락처 추가
     */
    public void add(String name, String phone) {
        validateInput(name, phone);

        if (phoneMap.containsKey(name)) {
            throw new IllegalArgumentException("이미 존재하는 연락처입니다.");
        }

        phoneMap.put(name, phone);
    }

    /**
     * 2) 이름으로 검색
     */
    public String search(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("이름과 전화번호를 입력하세요.");
        }

        if (!phoneMap.containsKey(name)) {
            throw new IllegalArgumentException("존재하지 않는 연락처입니다.");
        }

        return phoneMap.get(name);
    }

    /**
     * 3) 이름으로 삭제
     */
    public void delete(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("이름과 전화번호를 입력하세요.");
        }

        if (!phoneMap.containsKey(name)) {
            throw new IllegalArgumentException("존재하지 않는 연락처입니다.");
        }

        phoneMap.remove(name);
    }

    /**
     * 4) 전체 출력 (이름 기준 오름차순)
     */
    public void printAll() {
        System.out.println("-- 전체 연락처 ---");

        // HashMap의 keySet을 리스트로 만들고 정렬
        List<String> sortedNames = new ArrayList<>(phoneMap.keySet());
        Collections.sort(sortedNames);  // 오름차순 정렬

        for (String name : sortedNames) {
            System.out.println(name + " : " + phoneMap.get(name));
        }
    }

    /**
     * 공통 입력값 검증
     */
    private void validateInput(String name, String phone) {
        if (name == null || name.trim().isEmpty() ||
            phone == null || phone.trim().isEmpty()) {
            throw new IllegalArgumentException("이름과 전화번호를 입력하세요.");
        }
    }
}
/*# ② PhoneBook 클래스 구현

## 자료구조

- HashMap<String, String> 사용
- (이름 - 전화번호)

---

## 메서드 구현

### 1) add(String name, String phone)

- 연락처 추가
- 이미 존재하는 이름이면 예외 발생
- 이름 또는 전화번호가 null 또는 빈 문자열이면 예외 발생

예외 메시지

- 중복 추가 시 : "이미 존재하는 연락처입니다."
- 입력값 오류 시 : "이름과 전화번호를 입력하세요."

---

### 2) search(String name)

- 이름으로 전화번호 검색
- 존재하지 않으면 예외 발생

메시지 : "존재하지 않는 연락처입니다."

---

### 3) delete(String name)

- 이름으로 삭제
- 존재하지 않으면 예외 발생

---

### 4) printAll()

- 이름 기준 오름차순 정렬 후 전체 출력

출력 형식

- -- 전체 연락처 ---

김민수 : 010-9999-8888

홍길동 : 010-1234-5678

---*/