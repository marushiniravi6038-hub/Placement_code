package inheritance.java;

class Vechil{
	String brand;
	int speed;
	void start() {
		System.out.println("Vechil is going");
	}
}
class Car extends Vechil{
	String model;
	void displaycarDetails() {
		System.out.println("Car is a type of vechil");
	}
}

public class single_vechil_car {

	public static void main(String[] args) {
		Car c=new Car();
		c.start();
		c.displaycarDetails();
		c.brand = "Toyota";
		c.speed = 120;
		c.model = "Innova";
		System.out.println(c.brand);
		System.out.println(c.speed);
		System.out.println(c.model);
		

	}

}
