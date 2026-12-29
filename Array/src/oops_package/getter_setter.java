package oops_package;

class getset{
	private int age;
	public void setAge(int age) {
		this.age=age;// this keyword refers current object
	}
	public int getAge() {
		return age;
	}
}

public class getter_setter {

	public static void main(String[] args) {
		getset s=new getset();
		s.setAge(20);
		System.out.println(s.getAge());
		
		
		

	}

}
