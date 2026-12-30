package inheritance.java;

class Vehic{
	int speed;
	String brand;
}

class Car1 extends Vehic{
	int numberofDoors;
	
}

class Bike extends Vehic{
	boolean helmetRequired;
	
}
public class hierarchical_vehicle {

	public static void main(String[] args) {
		Car1 c=new Car1();
		Bike b=new Bike();
		b.helmetRequired=true;
		b.speed=80;
		b.brand="yamaha";
		
		c.brand="Toyota";
		c.speed=120;
		c.numberofDoors=4;
		
		System.out.println(b.helmetRequired);
		System.out.println(b.speed);
		System.out.println(b.brand);
		System.out.println(c.brand);
		System.out.println(c.speed);
		System.out.println(c.numberofDoors);
		
		

	}

}
