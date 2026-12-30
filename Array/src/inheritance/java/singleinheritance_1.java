package inheritance.java;

class Father{
	double money=2000;
	void showMoney() {
	System.out.println("Father has Rs:"+money);
	}
}
class Son extends Father{
	void useMoney() {
		System.out.println("Son is using father money");
	}
}


public class singleinheritance_1 {

	public static void main(String[] args) {
		Son s=new Son();
		s.showMoney();
		s.useMoney();
		

	}

}
