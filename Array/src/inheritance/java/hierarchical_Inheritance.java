package inheritance.java;

class Ani{
	void eat() {
		System.out.println("animal eats");
	}
}
class Dog1 extends Ani{
	void bark() {
		System.out.println("Dog barks");
	}
}
class Cat extends Ani{
	void meow() {
		System.out.println("Cat meow");
	}
}
public class hierarchical_Inheritance {
	

	public static void main(String[] args) {
		Dog1 d=new Dog1();
		d.eat();
		d.bark();
		Cat c= new Cat();
		c.eat();
		c.meow();
		

	}

}
