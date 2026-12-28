package oops_package;

class Student{
	int id;
	String name;
}

public class object_identity {

	public static void main(String[] args) {
		Student s1=new Student();
		Student s2=new Student();
		s1.id=101;
		s2.id=101;
		s1.name="Maru";
		s2.name="Maru";
		System.out.println(s1==s2);
		
		

	}

}
