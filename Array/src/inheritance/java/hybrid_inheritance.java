package inheritance.java;

class Animal{
	void eat() {
		System.out.println("Animal eats");
	}
	
}
class Dog extends Animal{
	void bark() {
		System.out.println("Dog barks");		
	}		
}
class Cat extends Animal{
	void meow() {
		System.out.println("Dog barks");			
	}	
}
class Puppy extends Dog{
	void weep() {
		System.out.println("Cat meow");
	}
	
	
}

public class hybrid_inheritance {

	public static void main(String[] args) {
		Cat c=new Cat();
		c.eat();
		c.meow();
		Puppy p=new Puppy();
		p.eat();
		p.weep();
		
		

	}

}
