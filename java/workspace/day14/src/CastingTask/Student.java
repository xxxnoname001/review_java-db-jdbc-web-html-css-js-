package CastingTask;
//Student 클래스
//필드 : boolean stu
//생성자 : 매개변수 stu도 포함
//메소드 : study()   
// 이름이 공부합니다 출력
//메소드 오버라이딩 : 이름은 학생입니다 출력
public class Student extends Person{
	   // 필드
	   private boolean stu;

	   // 생성자
	   public Student(String name, boolean stu) {
	      super(name);
	      this.stu = stu;
	   }

	   // boolean 필드인 경우 getter는 is + 필드명
	   public boolean isStu() {
	      return stu;
	   }

	   // 메소드 오버라이딩
	   @Override
	   void introduce() {
	      System.out.println(this.getName() + "이/가 학생입니다");
	   }

	   void study() {
	      System.out.println(this.getName() + "이/가 공부합니다");
	   }
}






//
//
////필드
//boolean stu;
////생성자
//public Student(String name, int age,boolean stu) {
//	super(name);
//	this.stu= stu;
//}
////매소드
//@Override
//void introduce(String name, int age) {
//	// TODO Auto-generated method stub
//	
//}
//
//void study(String name) {
//	System.out.println(name + "공부합니다");
//}