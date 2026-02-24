package listTest;
//강사님이 삭제하려던거 중간에 받아옴.. 몰라도 되는 부분이랄까나? 이해할거면 해보셈 ㅇㅇ
class A<T extends Number>{
   T data;
   //Number 클래스를 상속받은 타입만 가능
   //Integer, Long, Double, ..
   //String 불가
}
class B<T extends Runnable>{
   //Runnable을 구현한 클래스만 가능 => 인터페이스 제한
}
//class C<?>{
//   <?> 와일드카드
//}
//
//class D<? extends T>{
//   //상한 제한 와일드카드
//   
//}

public class AMain{
   public static void main(String[] args) {
//      A<String> a = new A<>();
      A<Integer> a1 = new A<>();
      
   }
   
   
}
