package ex06;

import java.util.Arrays;

//문제 6. 다음과 같은 정수 배열이 있을 때, 최대값과 최소값을 출력하는 메소드를 작성하시오.
//메소드 호출 방법 4가지에 맞는 메소드를 각각 정의할 것 (반환값 유무와 매개변수 유무의 조합)
//- 메소드명은 다음과 같이 작성할 것 : minMax01, minMax02, minMax03, minMax04
//- main 메소드에서 객체를 생성한 후, 모든 메소드를 호출하여 결과를 확인할 것
public class Ex06 {
 void minMax01() {
	 int[] a = new int[] {7,9,55,2,1};
	 Arrays.sort(a);
	 System.out.println("최솟값:"+a[0]);
	 System.out.println("최솟값:"+a[a.length-1]);
 }
 String minMax02() {
	 int[] b = new int[] {5,9,2,6,1}; 
	 int num=0;
	 for(int i =0; i < b.length; i++) {
		 	for(int j =0; j<b.length;j++){
		 		if(b[i]<b[j]) {
		 			num = b[i];
		 			b[i] = b[j];
		 			b[j] =num;
		 		}
		 	}
	 }
	 System.out.println("최솟값:"+b[0]);
	 System.out.println("최솟값:"+b[b.length-1]);
	 String a = "최솟값은 "+b[0]+"최댓값은"+b[b.length-1];
	 return a;
 }
 void minMax03() {}
 void minMax04() {}
 public static void main(String[] args) {
	Ex06 check01 = new Ex06();
	Ex06 check02 = new Ex06();
	Ex06 check03 = new Ex06();
	Ex06 check04 = new Ex06();
	
	check01.minMax01();//매개변수X,리턴값X
	check02.minMax02();//매개변수X,리턴값0
	check03.minMax03();//매개변수0,리턴값X
	check04.minMax04();//매개변수0,리턴값0
	char c = 66;
	System.out.println(c);
	String a = "apple";
	a+= "banana";
	System.out.println(a);
}
}
