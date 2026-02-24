package setTask;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import java.util.Scanner;

// 
public class BasicTask02 {
   public static void main(String[] args) {
      // List 사용(시간 15분)
      Random r = new Random();
      Scanner sc = new Scanner(System.in);
      // 1) Random 클래스를 이용해서 1 ~ 45 사이의 숫자 6개를 중복없이 생성
      // 2) 생성된 번호를 리스트 lotto에 저장한다
      ArrayList<Integer> lotto = new ArrayList<>();

      while (lotto.size() < 6) {
         int num = r.nextInt(45) + 1;
         if (!lotto.contains(num)) {
            lotto.add(num);
         }
      }

      // 3) 사용자에게 1 ~ 45사이 숫자 6개를 입력받아 user에 저장
      ArrayList<Integer> user = new ArrayList<>();
      System.out.println("1 ~ 45사이의 숫자 6개 입력 : ");

      while (user.size() < 6) {
         int num = sc.nextInt();

         if (num < 1 || num > 45) {
            System.out.println("범위 초과! 다시 입력");
            continue;
         }
         if (user.contains(num)) {
            System.out.println("중복! 다시 입력!!");
            continue;
         }
         user.add(num);

      }

      // 4) 로또번호와 user가 작성한 번호를 비교해서 일치하는 개수를 구한다
      int count = 0;

      for (int n : user) {
         if (lotto.contains(n)) {
            count++;
         }
      }

      // 5) 로또번호와 user가 작성한 번호를 각각 오름차순 정렬해서 출력한다
//      정렬
//      Collections.sort();
      Collections.sort(lotto);
      Collections.sort(user);

      System.out.println("로또 번호 : " + lotto);
      System.out.println("내가 입력한 번호 : " + user);
      System.out.println("일치 개수 : " + count + "개 맞았습니다!");
   }

}
