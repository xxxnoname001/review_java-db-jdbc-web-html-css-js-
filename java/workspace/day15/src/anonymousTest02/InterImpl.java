package anonymousTest02;
// 3명의 학생의 수학점수를 입력받고
// 각 점수를 배열에 저장 후
// 합계와 평균과 학점을 구하는 추상 메소드를 3개 만들고
// 구현하는 클래스 생성 후(InterImpl 클래스)
// InterMain 클래스에서 객체 생성 후 메소드 호출하기
public class InterImpl implements InterA {

	@Override
	public int add(int a, int b, int c) {
		// TODO Auto-generated method stub
	return a+b+c;
		
	}
	@Override
	public void avg() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void rating() {
		// TODO Auto-generated method stub
		
	}
//구현으로 상속받아 구현했냐!
}
