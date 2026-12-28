package oops_package;

public class student_name {
	
	String name;
	int age;
	
	student_name(){
		name="Maru";
		age=20;
	}
	

	public static void main(String[] args) {
		student_name s=new student_name();
		System.out.println("Name: " + s.name);
	    System.out.println("Age: " + s.age);

	}

}
