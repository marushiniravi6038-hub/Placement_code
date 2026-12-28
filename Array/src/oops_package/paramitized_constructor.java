package oops_package;

class Student2{
	int id;
	String name;
	Student2(int i,String n){
		id=i;
		name=n;
	}
	void display() {
		System.out.println(id);
		System.out.println(name);
	}
}

public class paramitized_constructor {

	public static void main(String[] args) {
		Student2 s1=new Student2(101,"Arun");
		Student2 s2=new Student2(102,"Priya");
		Student2 s3=new Student2(102,"Abi");
		s1.display();
		s2.display();
		s3.display();
		

	}

}
