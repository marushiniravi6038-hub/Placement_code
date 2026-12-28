package oops_package;

class Student3 {
	int id;
	String name;
	int marks;
	Student3(){
		id=0;
		name="Unknown";
		marks=0;
	}
	Student3(int i,String n ){
		id=i;
		name=n;
		marks=0;
	}
	Student3(int i,String n, int m){
		id=i;
		name=n;
		marks=m;
		
	}
	
	void display() {
		System.out.println(id+" "+name+" "+marks);
	}
	
}

public class overloading {

	public static void main(String[] args) {
		Student3 s1=new Student3();
		Student3 s2=new Student3(102,"Priya");
		Student3 s3=new Student3(102,"Abi",98);
		s1.display();
		s2.display();
		s3.display();
		
		

	}

}
