package casting04;

//4번 : 캐스팅 연습 - 부모클래스
public class Hero {
   // 필드
   private String name;

   // 생성자
//   public Hero(String name) {
//      super();
//      this.name = name;
//   }
   // getter 메소드
   public String getName() {
      return name;
   }

   // setter 메소드
   public void setName(String name) {
      this.name = name;
   }

   // 메소드
   void superPower() {
      if (name != null) {
         System.out.println(this.name + "이/가 슈퍼파워를 사용합니다");
      } else {
         System.out.println("이름이 설정되지 않았습니다");
      }
   }

   void say() {
      if (name != null) {
         System.out.println(this.name + "이/가 대사를 외칩니다");
      } else {
         System.out.println("이름이 설정되지 않았습니다");
      }
   }

}
