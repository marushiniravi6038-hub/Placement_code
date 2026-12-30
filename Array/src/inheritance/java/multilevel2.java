package inheritance.java;

class Animals{
	void eat() {
		System.out.println("animal eats");
	}
}
class Dog extends Animals{
	void bark() {
		System.out.println("Dog barks");
	}
}
class Puppy extends Dog{
	void weep() {
		System.out.println("Puppy Weeps");
	}
}

public class multilevel2 {

	public static void main(String[] args) {
		Puppy p1= new Puppy();
		p1.weep();
		p1.bark();
		p1.eat();
		

	}

}
