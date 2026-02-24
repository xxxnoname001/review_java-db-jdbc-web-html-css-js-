package interfaceTest02;

//9-4 : 클래스 다중 상속이 안되는 이유
public class Child2 extends ParentA/* , ParentB */{
	// 2개의 부모 클래스 중 run 메소드가 어느 클래스에 속하는지 
	// 알 수 없기 때문에 클래스는 단일 상속만 가능
	
}
