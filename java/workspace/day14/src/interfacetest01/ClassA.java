package interfacetest01;

//8-2번 : 인터페이스를 구현하는 클래스
public class ClassA implements Inter {

	@Override
	public void method1() {
		System.out.println("method1 오버라이딩");
	}

	@Override
	public void method2() {
		System.out.println("method2 오버라이딩");
	}

}
