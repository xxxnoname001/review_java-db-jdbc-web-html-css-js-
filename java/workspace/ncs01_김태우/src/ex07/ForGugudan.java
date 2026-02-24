package ex07;
//(1) for문 이용 : 제시된 코드를 수정하여 출력 결과가 동일하게 나오도록 완성하시오.
//
//클래스명 : ForGugudan
//
//public class ForGugudan {
//   public static void main(String[] args) {
//       for (int i = 2; i <= 9; i++) {
//           for (int j = 1; j <= 9; j++) {
//               System.out.printf("%d x %d = %-2d ", i, j, i * j);
//           }
//       }
//   }
//}
public class ForGugudan {
  public static void main(String[] args) {
	  

  for (int j = 1; j <= 9; j++) {
      for (int i = 2; i <= 9;i++) {
          System.out.printf("%d x %d = %-2d ", i, j, i * j);
          
      }
      System.out.println();
  }
}
}
