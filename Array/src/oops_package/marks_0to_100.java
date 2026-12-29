package oops_package;

class Marks{
	private int marks;
	
	void mark(int marks) {
		if(marks>=0 && marks<=100) {
			this.marks=marks;
		}
		else {
			System.out.println("Invalid");
		}
	}
	
	void display() {
		System.out.println("marks:"+marks);
	}
}

public class marks_0to_100 {

	public static void main(String[] args) {
		Marks m= new Marks();
		m.mark(90);
		m.display();
		

	}

}
