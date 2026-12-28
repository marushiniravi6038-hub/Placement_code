package oops_package;

public class car {
	String colour="Red";
	int speed=0;
	void accelerate() {
		speed=speed+20;
	}
	void brake() {
		speed=0;
	}
	void display() {
		System.out.println("Colour:" +colour);
		System.out.println("Speed:"+speed);
	}
	
   
	public static void main(String[] args) {
		car c1=new car();// without new keyword you cannot create class c1 is reference
		c1.display();
		c1.accelerate();
		c1.display();
		c1.brake();
		c1.display();
		

	}

}
 
