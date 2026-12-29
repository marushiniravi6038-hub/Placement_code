package oops_package;

class Mobile{
	private String brand;
	private String model;
	private double price;
	//setter for brand
	public void setBrand(String brand) {
		this.brand=brand;	
	}
	//getter for brand
	public String getBrand() {
		return brand;	
	}
	
	public void setModel(String model) {
		this.model=model;
	}
	public String getModel() {
		return model;
	}
	
	public void setPrice(double price) {
		this.price=price;
	}
	public double getPrice() {
		return price;
	}
}

public class mobile_get_set {

	public static void main(String[] args) {
		Mobile m=new Mobile();
		m.setBrand("Samsung");
		m.setModel("s25 ultra");
		m.setPrice(150000);
		System.out.println("Brand:"+m.getBrand());
		System.out.println("Price:"+m.getPrice());
		System.out.println("Model:"+m.getModel());
		

	}

}
