package inheritance.java;

class Stud{
	int rollNo;
	String name;
	Stud(String name, int rollNo){
		this.name=name;
		this.rollNo=rollNo;
		System.out.println("Strudent called constructor");
	}
	
}
class Exam extends Stud{
	int mark1;
	int mark2;
	int mark3;
	Exam(String name, int rollNo,int m1, int m2, int m3){
		super(name,rollNo);
		this.mark1=m1;
		this.mark2=m2;
		this.mark3=m3;
		System.out.println("Exam constructor is called");	
	}	
}
class Result extends Exam{
	int total;
	int average;
	Result(String name,int rollNo, int m1, int m2, int m3){
		super(name,rollNo,m1,m2,m3);
		
	}
	void displayResult() {
		total = mark1 + mark2 +mark3;
		average= total/3;
		
		System.out.println("Total: " + total);
		System.out.println("Average: " + average);	
	}
}

public class student_multilevel {

	public static void main(String[] args) {
		Result r=new Result("Anu",101,80,90,100);
		r.displayResult();

	}

}
