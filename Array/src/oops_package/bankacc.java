package oops_package;

class bank{
	static String name;
	String accountholder;
}

public class bankacc {
	

	public static void main(String[] args) {
		bank.name="SBI";
		bank b1= new bank();
		bank b2= new bank();
		b1.accountholder="anu";
		b2.accountholder="abhi";
		
		System.out.println(bank.name);
		System.out.println(b1.accountholder);
		System.out.println(b2.accountholder);

	}

}
