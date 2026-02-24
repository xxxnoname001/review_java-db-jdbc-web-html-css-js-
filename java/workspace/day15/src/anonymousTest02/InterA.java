package anonymousTest02;
//4번 : 연습 문제
public interface InterA {
   // 3명의 학생의 수학점수를 입력받고
   // 각 점수를 배열에 저장 후
   // 합계와 평균과 학점을 구하는 추상 메소드를 3개 만들고
   // 구현하는 클래스 생성 후(InterImpl 클래스)
   // InterMain 클래스에서 객체 생성 후 메소드 호출하기
abstract int add (int a, int b, int c);
abstract void avg ();
abstract void rating ();
   
   // 구현하는 클래스 없이 InterMain 클래스에서 익명클래스를 이용하여 
   // 객체 생성 후 메소드 호출하기

}