package oops_package;

public class bank_account {
	int accountNumber;
    String accountHolder;
    double balance;

    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposited: " + amount);
    }

    void withdraw(double amount) {

        if(amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawn: " + amount);
        }
        else {
            System.out.println("Insufficient Balance");
        }
    }

    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Current Balance: " + balance);
    }

    public static void main(String[] args) {

        bank_account b = new bank_account();

        b.accountNumber = 12345;
        b.accountHolder = "Marushini";
        b.balance = 5000;

        b.deposit(2000);
        b.withdraw(1000);

        b.displayBalance();
	

	   
	    
	}
}


