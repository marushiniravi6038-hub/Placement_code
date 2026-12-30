package inheritance.java;

class Shape{
	
}
class Circle extends Shape{
	int radius;
	void CalculateArea() {
	double area= 3.14*radius*radius;
	System.out.println("Circular Area:"+area);
	
}
}

class Rectangle extends Shape{
	int length;
	int breadth;
	void CalculateArea(){
		int area=length*breadth;
		System.out.println("Rectangle Area:"+area);
	}
	
}
public class hierarchical_shape {

	public static void main(String[] args) {
		Rectangle r= new Rectangle();
		Circle c=new Circle();
		c.radius=5;
		r.length=10;
		r.breadth=5;
		c.CalculateArea();
		r.CalculateArea();
		
		
		

	}

}
