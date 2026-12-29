package oops_package;


public class employee_static {
	
	static class employee {
		int id;
		String name;
		static String companyName = "ABC Technologies";
	}
		
	public static void main(String[] args) {
		
		employee e1=new employee();
		employee e2=new employee();
		
		e1.id=101;
		e2.id=102;
		e1.name="Anu";
		e2.name="Abi";
		System.out.println(e1.id);
		System.out.println(e1.name);
		System.out.println(employee.companyName);
		
		System.out.println(e2.id);
		System.out.println(e2.name);
		System.out.println(employee.companyName);

	}

}

