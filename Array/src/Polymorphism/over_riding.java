package Polymorphism;

class Anima{
	void sound(){
		System.out.println("Animal makes sound");
	}
}

class Dg extends Anima{
    @Override
	void sound() {
		System.out.println("Dog barks");
	}
}
class Cat extends Anima{
	@Override
	void sound() {
		System.out.println("Cat meows");
	}
}

public class over_riding {

	public static void main(String[] args) {
		Dg d=new Dg();
		Cat c=new Cat();
		d.sound();
		c.sound();
		
		
		

	}

}
