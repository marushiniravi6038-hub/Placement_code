package Polymorphism;

class Ani{
	void sound() {
		System.out.println("Animal makes sound");
	}
}

class D extends Ani{
	void sound() {
		System.out.println("Dog barks");		
	}
}

class C extends Ani{
	void sound() {
		System.out.println("Cat meow");
	}
}

public class sample {

	public static void main(String[] args) {
		Ani a; // first ani
		a=new D();
		a.sound();
		a=new C();
		a.sound();
		

	}

}
