package oops_package;

public class paramcon_emp {

    int employeeId;
    String name;
    double salary;

    paramcon_emp(int id, String n, double s) {

        employeeId = id;
        name = n;
        salary = s;
        
    }    
	

	public static void main(String[] args) {
		paramcon_emp e = new paramcon_emp(102,"abi",24000);
		
		System.out.println("Employee ID: " + e.employeeId);
        System.out.println("Name: " + e.name);
        System.out.println("Salary: " + e.salary);
		

	}

}
