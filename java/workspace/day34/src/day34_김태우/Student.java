package day34_김태우;

public class Student {
	private String name;
	private int korean;
	private int english;
	private int math;
	
	
//	int k, int e, int m
//	this.korean=k;
//	this.english=e;
//	this.math=m;
	//throw 예외처리 잘 생각할것
	public Student(String n, int k, int e, int m) {
	    if (k < 0 || k > 100 || e < 0 || e > 100 || m < 0 || m > 100) {
	    	throw new IllegalArgumentException("점수는 0~100 사이여야 합니다.");
	    	}
		this.name=n;
		this.korean=k;
		this.english=e;
		this.math=m;
	}
	
	
	
	int getTotal() {
		int plus = this.korean+this.english+this.math;
		return plus;
		}
	double getAverage() {
		double avg = (this.korean+this.english+this.math)/3;
		return avg;
	}
	String getGrade() {
		String Grade = "";
		if(getAverage()>=90) {
			Grade="우수";
		}else if(getAverage()<90){
			Grade="일반";
		}
		return Grade;
	}
	//cntl+shift+s+s
	@Override
	public String toString() {
		return "이름: "+ this.name + " | 국어: " + this.korean + " | 영어: " + this.english + " | 수학: " + this.math
				+ " | 총점: " + getTotal() + " | 평균: " + getAverage() + " | 등급: " + getGrade();
	}
}

/*# ① Student 클래스 구현

## 필드

- name (String)
- korean (int)
- english (int)
- math (int)

---

## 생성자

- 모든 필드를 초기화하는 생성자 작성
- 단, 각 점수는 0 이상 100 이하만 허용
- 범위를 벗어나면 예외 발생

예외 조건

- 예외 타입 : IllegalArgumentException
- 메시지 : "점수는 0~100 사이여야 합니다."

---

## 메서드 구현

### 1) getTotal()

- 국어 + 영어 + 수학 합계를 반환

---

### 2) getAverage()

- 평균을 반환
- 소수점 첫째 자리까지 출력되도록 처리

---

### 3) getGrade()

- 평균이 90 이상이면 → "우수"
- 90 미만이면 → "일반"

---

### 4) toString()

아래 형식으로 출력되도록 오버라이딩 하시오.

이름: 홍길동 | 국어: 90 | 영어: 85 | 수학: 92 | 총점: 267 | 평균: 89.0 | 등급: 일반*/
