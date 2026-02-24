package anonymousTest02;

import java.util.Scanner;

//4번 : 연습문제
public class InterMain {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int[] score = new int[3];
      score[0]=sc.nextInt();
      score[1]=sc.nextInt();
      score[2]=sc.nextInt();
      sc.nextLine();
      
      InterA a = new InterA() {
		
		@Override
		public void rating() {
			// TODO Auto-generated method stub
			
		}
		
		@Override
		public void avg() {
			// TODO Auto-generated method stub
			
		}
		
		@Override
		public int add(int a, int b, int c) {
			// TODO Auto-generated method stub
		return a+b+c;
			
		}
	};
     int A =a.add(score[0],score[1],score[2]) ;
   System.out.println(A);
   
   
   
   
   
   		InterImpl b = new InterImpl();
   		int B =b.add(score[0],score[1],score[2]);
   		System.out.println(B);
   }
   //객체생성후 익명클래스로 받아왔냐
}
