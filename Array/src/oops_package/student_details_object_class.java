package oops_package;

class Details {
	String name;
	double marks;
	int rollno;
}

public class student_details_object_class {

	public static void main(String[] args) {
		Details s1=new Details();
		s1.rollno=101;
		s1.name="Maru";
		s1.marks=95;
		System.out.println("Roll Number: " + s1.rollno);
	    System.out.println("Name: " + s1.name);
	    System.out.println("Marks: " + s1.marks);

	}

}
