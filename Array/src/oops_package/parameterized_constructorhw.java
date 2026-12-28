package oops_package;

class Param{
	int id;
	String name;
	Param(int i, String n){
		id=i;
		name=n;	
	}
	void display() {
		System.out.println(id);
		System.out.println(name);
	}
	
}


public class parameterized_constructorhw {

	public static void main(String[] args) {
		Param s1= new Param(101,"abi");
		Param s2=new Param(102,"anu");
		s1.display();
		s2.display();
		
		

	}

}
