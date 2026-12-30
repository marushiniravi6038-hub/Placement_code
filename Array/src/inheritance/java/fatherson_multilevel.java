package inheritance.java;

class Grandfather{
	int house=1;
	void displayHouse() {
		System.out.println("House:"+house);
	}
}
class Father1 extends Grandfather{
	int car=1;
	void displayCar() {
		System.out.println("Car:"+car);
	}
}
class Son1 extends Father1{
	int bike=1;
	void displayBike() {
		System.out.println("Bike:"+bike);
	}
}

public class fatherson_multilevel {

	public static void main(String[] args) {
		Son1 s=new Son1();
		s.displayBike();
		s.displayCar();
		s.displayHouse();
		

	}

}
