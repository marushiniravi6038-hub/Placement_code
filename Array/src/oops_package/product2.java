package oops_package;

class Product1{
	private int id;
	private String name;
	private double quantity;
	
	public void setData(int id,String name, double quantity) {
		this.id=id;
		this.name=name;
		this.quantity=quantity;
	   
	}
	public void display() {
		System.out.println("Id:"+id);
		System.out.println("Name:"+name);
		System.out.println("Quantity:"+quantity);
		
	}
	
}
public class product2 {

	public static void main(String[] args) {
		Product1 p1= new Product1();
		p1.setData(101,"Anu",1.5);
		p1.display();
		
		

	}

}
