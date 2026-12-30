package inheritance.java;

class Perso{
	int age;
	String name;
}

class Studen extends Perso{
	int rollNo;
	
}

class Teacher extends Perso{
	String Subject;
}

public class hierarchical_person_student {

	public static void main(String[] args) {
		Teacher t=new Teacher();
		Studen s=new Studen();
		s.name="Anu";
		s.age=20;
		s.rollNo=101;
		
		t.name="Abi";
		t.age=35;
		t.Subject="Java";
	    System.out.println("Student Details:");
		System.out.println(s.name);
		System.out.println(s.age);
		System.out.println(s.rollNo);
		
		System.out.println("Teacher Details:");
	    System.out.println("Name: " + t.name);
	    System.out.println("Age: " + t.age);
	    System.out.println("Subject: " + t.Subject);
		
		
		

	}

}
