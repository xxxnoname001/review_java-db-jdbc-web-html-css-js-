package abstractTest02;
//7 : 추상클래스와 강제성
public class Cat extends Animal{

   @Override
   void crying() {
      System.out.println(this.name + " 야옹~~");
   }
   

}