package oops_package;

class Employeedetails{
	String name;
	double salary;
	int id;
}

public class employee {

	public static void main(String[] args) {
		Employeedetails s1=new Employeedetails();
		Employeedetails s2=new Employeedetails();
		s1.id=101;
		s1.name="Maru";
		s1.salary=95000;
		s2.id=102;
		s2.name="Mathu";
		s2.salary=80000;
		System.out.println("Employee Id: " + s1.id);
	    System.out.println("Name: " + s1.name);
	    System.out.println("Salary: " + s1.salary);
	    System.out.println("Employee Id: " + s2.id);
	    System.out.println("Name: " + s2.name);
	    System.out.println("Salary: " + s2.salary);
	    


	}

}
