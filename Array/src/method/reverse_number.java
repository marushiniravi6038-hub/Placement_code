package method;
import java.util.*;


public class reverse_number { //class
	static int reversenumber(int num) { // method is created
		int reverse=0;
		
		while(num > 0) {
			int digit = num %10;
			reverse=reverse*10+digit;
			num = num/10;				
		}
		return reverse;
		
		
		
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number:");
		int n= sc.nextInt();
		int result = reversenumber(n);
		System.out.println("Reversed number:"+result);	
		

	}

}
