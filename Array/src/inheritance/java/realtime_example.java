package inheritance.java;

class Person{
	int age;
	String name;
	Person(String name, int age){
		this.name=name;
		this.age=age;
		System.out.println("Person constructor called");
	}
	
	
}
class Employee extends Person{
	int employeeId;
	double salary;
	Employee(String name, int age,int employeeId, double salary){
		super(name,age);
		this.employeeId=employeeId;
		this.salary=salary;
		System.out.println("Employee constructor called");
	}
	
}
class Manager extends Employee{
	String department;
	Manager(String name,int age, int employeeId,double salary,String department){
		super(name,age,employeeId,salary);
		
		System.out.println("Manager constructor called");
	}
	void display() {
		System.out.println("Name:"+name);
		System.out.println("Age:"+age);
		System.out.println("Employee id:"+employeeId);
		System.out.println("Salary:"+salary);
		System.out.println("Department:"+department);	
		
	}
	
	
	
	
}

public class realtime_example {

	public static void main(String[] args) {
		Manager m=new Manager("Priya",20,101,50000,"CSE");
		m.display();
		
		
		

	}

}
