package oops_package;

class Getsetstudent {
	private int rollnum;
	private String name;
	public void setData(int r, String n) {
		rollnum=r;
		name=n;		
	}
	public void display() {
		System.out.println("Roll num:"+rollnum);
		System.out.println("Name:"+name);
	}
}


public class set_data {

	public static void main(String[] args) {
		Getsetstudent  s=new Getsetstudent ();
		s.setData(101,"Anu");
		s.display();
		

	}

}
