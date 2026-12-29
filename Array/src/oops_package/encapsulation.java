package oops_package;

class bankaccount{
	private double balance;
	public void deposite(double amount){
	
		if(amount>0) {
			balance = balance+amount;
			System.out.println("Amount Deposited");
		}
		else {
			System.out.println("Invalid");
		}
	}
	public void withdraw(double amount) {
		if(amount>0 && amount<=balance) {
			balance=balance-amount;
			System.out.println("Withdraw Successful");
		}
		else {
			System.out.println("Insufficient Balance");
		}
	}
	public double getbalance() {
		return balance;
	}
}

public class encapsulation {

	public static void main(String[] args) {
		
		bankaccount b = new bankaccount();
		b.deposite(5000);
		b.withdraw(2000);
		System.out.println(b.getbalance());
		
		
		
		

	}

}
