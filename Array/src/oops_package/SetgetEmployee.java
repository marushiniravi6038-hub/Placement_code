package oops_package;

class GetSetEmployee{
	private int id;
	private String name;
	private double salary;
	
	public void setData(int id, String name, double salary) {
		this.id=id;
		this.name=name;
		this.salary=salary;
	}
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public double getSalary() {
		return salary;
	}
}


public class SetgetEmployee {

	public static void main(String[] args) {
		GetSetEmployee e=new GetSetEmployee();
		e.setData(1,"Anu",200000);
		System.out.println("Id:"+e.getId());
		System.out.println("Name:"+e.getName());
		System.out.println("Salary:"+e.getSalary());
		
		

	}

}
