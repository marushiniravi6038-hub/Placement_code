package oops_package;

public class rectangle{
	int length;
	int breadth;

void Area(){
	int area=length*breadth;
	System.out.println(area);
	
}
void Perimeter() {
	int perimeter = 2 *(length +breadth);
	System.out.println(perimeter);
}

	




	public static void main(String[] args) {
		rectangle r = new rectangle();
		r.length = 10;
		r.breadth=5;
		
		r.Area();
		r.Perimeter();
		

	}

}
