package oops_package;

class Car {

    String brand;
    String model;
    static int wheels = 4;

}
public class car_static {

	public static void main(String[] args) {
		
		 Car c1 = new Car();
	     Car c2 = new Car();
	     c1.brand = "Toyota";
	     c1.model = "Innova";
	     c2.brand = "Hyundai";
	     c2.model = "Creta";
	     System.out.println("Car 1:");
	     System.out.println("Brand: " + c1.brand);
	     System.out.println("Model: " + c1.model);
	     System.out.println("Wheels: " + Car.wheels);

	     System.out.println("Car 2:");
	     System.out.println("Brand: " + c2.brand);
	     System.out.println("Model: " + c2.model);
	     System.out.println("Wheels: " + Car.wheels);

		

	}

}
