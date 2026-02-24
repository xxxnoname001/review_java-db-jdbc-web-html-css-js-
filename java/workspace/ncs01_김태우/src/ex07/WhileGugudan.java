package ex07;
//(2) while문 이용 : 위 조건을 만족하도록 중첩 while문을 사용하여 작성하시오.
//
//클래스명 : WhileGugudan
public class WhileGugudan {
	public static void main(String[] args) {
//		for (int i = 1; i <= 9; i++) {
//			for (int j = 2; j <= 9; j++) {
//			System.out.printf("%d x %d = %-2d ", j, i, i * j);
//			}
//			System.out.println();
//		}
int i=1;

		while(i<=9) {
			int j=2;
			while(j<=9) {
				System.out.printf("%d x %d = %-2d\t", i, j, i * j);
				j++;
			}
			System.out.println();
i++;
		}
	}

}


