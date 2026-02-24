package CastingTask;

class Animal {
	public void cry() {
		System.out.println("Animal sound");
	}
}
//Animal 부모인 클래스임 
//운다는 매서드잇음


class Cat extends Animal {
	@Override
	public void cry() {
		System.out.println("Meow");
	}
}
//Animal을 상속받은 자식 클래스
//운다는 매서드 오버라이딩함 Cat이라 Meww소리로 울게끔

class Dog extends Animal {
	@Override
	public void cry() {
		System.out.println("Woof");
	}
}
//Animal을 상속받은 자식 클래스
//운다는 매서드 오버라이딩함 Dog이라 Woof소리로 울게끔

class Mouse extends Animal {
	@Override
	public void cry() {
		System.out.println("Squeak");
	}
}
//Animal을 상속받은 자식 클래스
//운다는 매서드 오버라이딩함 Mouse이라 Squeak소리로 울게끔


public class AnimalMain {
	public static void main(String[] args) {
		Animal animal = new Animal();//부모클래스 객체생성
		Cat cat = new Cat();//자식클래스 객체생성
		Dog dog = new Dog();//자식클래스 객체생성
		Mouse mouse = new Mouse();//자식클래스 객체생성

		printCrying(animal);//animal.cry();
		printCrying(cat);//cat.cry();
		printCrying(dog);//dog.cry();
		printCrying(mouse);//mouse.cry();
	}

	public static void printCrying(Animal animal) {//<<<매개변수로 들어올 때 업캐스팅된상태
		if (animal instanceof Cat) {//animal 객체 입력 타입이 Cat클래스 타입인가?
			Cat cat = (Cat) animal;//다운캐스팅
			cat.cry();
		} else if (animal instanceof Dog) {//animal 객체 입력 타입이 Dog클래스 타입인가?
			Dog dog = (Dog) animal;//다운캐스팅
			dog.cry();
		} else if (animal instanceof Mouse) {//animal 객체 입력 타입이 Mouse클래스 타입인가?
			Mouse mouse = (Mouse) animal;//다운캐스팅
			mouse.cry();
		} else {//cat, dog, mouse 전부 아니라면 animal.cry();실행할것
			animal.cry();
		}
	}
}
