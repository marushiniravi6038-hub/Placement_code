package inheritance.java;

class Person1{
	int age;
	String name;
	
}
class Student extends Person1{
	int rollno;
	int marks;
}

public class Single_Person {

	public static void main(String[] args) {
		Student s=new Student();
		s.name="Anu";
		s.age=20;
		s.rollno=101;
		s.marks=100;
		System.out.println(s.name);
		System.out.println(s.age);
		System.out.println(s.rollno);
		System.out.println(s.marks);
		

	}

}
