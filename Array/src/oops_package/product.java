package oops_package;

class Product{
	private int id;
	private String name;
	private double quantity;
	
	public void setData(int id, String name, double quantity) {
		this.id=id;
		this.name=name;
		this.quantity=quantity;	
	}
	public int getId() {
		return id;	
	}
	public String getName() {
		return name;
	}
	public double getQuantity() {
		return quantity;
	}
}

public class product {

	public static void main(String[] args) {
		Product p1=new Product();
		p1.setData(1,"Anu",1.2);
		System.out.println("Id:"+p1.getId());
		System.out.println("Name:"+p1.getName());
		System.out.println("Quantity:"+p1.getQuantity());
		
		

	}

}
