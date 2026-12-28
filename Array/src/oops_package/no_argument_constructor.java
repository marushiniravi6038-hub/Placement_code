package oops_package;

class Argument{
	int id;
	String name;
	Argument(){
		id=101;
		name="Maru";	
	}
	void display() {
		System.out.println(id);
		System.out.println(name);
	}
	
	
}

public class no_argument_constructor {

	public static void main(String[] args) {
		Argument s1=new Argument();
		s1.display();
		

	}

}
