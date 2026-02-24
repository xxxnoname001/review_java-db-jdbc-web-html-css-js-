package CastingTask;
//Person 클래스
//필드 : 이름, 나이, 생년월일(8자리)
//메소드 : introduce() 이름, 나이입니다 출력

public class Person {
	  // 필드
	   private String name;
	   private int age;
	   private String birth;

	   // 생성자
	   public Person(String name) {
	      super();
	      this.name = name;
	   }

	   // 메소드
	   public int getAge() {
	      return age;
	   }

	   public void setAge(int age) {
	      this.age = age;
	   }

	   public String getBirth() {
	      return birth;
	   }

	   public void setBirth(String birth) {
	      this.birth = birth;
	   }

	   public String getName() {
	      return name;
	   }

	   void introduce() {
	      System.out.println("이름은 " + this.name + ", 나이는 " + this.age + "입니다");
	   }
	
}






//
//protected String name;
//private int age;
//private int birth;
//
//void introduce(String name, int age) {
//	this.name = name;
//	this.age= age;
//	System.out.println(this.name + "," + this.age +"입니다");
//}
//
//// getter 메소드
//public String getName() {
//	return name;
//}
//public int getage() {
//	return age;
//}
//
//// setter 메소드
//public void setName(String name) {
//	this.name = name;
//}
//public void setage(int age) {
//	this.age = age;
//}