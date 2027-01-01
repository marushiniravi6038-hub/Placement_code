package inheritance.java;

class Person{
	String name;
	int age;
	Person(String name, int age){
		this.name=name;
		this.age=age;
		System.out.println("Person constructor called");
		
	}
}
class Emp extends Person{
	int employeeId;
	double salary;
	Emp(String  name, int age, int employeeId, double salary){
		super(name,age);
		this.employeeId=employeeId;
		this.salary=salary;
		System.out.println("Employee constructor called:");
	}
	
	
}
class Managers extends Emp{
	String department;
	Managers(String  name, int age, int employeeId, double salary,String department){
		super(name,age,employeeId,salary);
		this.department=department;
		System.out.println("Manager constructor called:");
		
	}
	void display() {
		System.out.println("Name:"+name);
		System.out.println("Age:"+age);
		System.out.println("EmployeeId:"+employeeId);
		System.out.println("Salary:"+salary);
		System.out.println("Department:"+department);
		
	}
	
	
}

public class all_inheritance {

	public static void main(String[] args) {
		Managers m=new Managers("Maru",20,160,100000,"CSE");
		m.display();
		
		

	}

}
