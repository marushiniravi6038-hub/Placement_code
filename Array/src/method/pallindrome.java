package method;
import java.util.*;

public class pallindrome {
	static int pallindrome_number(int num) {
		int reverse=0;
		
		while(num > 0) {
			int digit = num %10;
			reverse=reverse*10+digit;
			num = num/10;				
		}
		return reverse;
		
		
		 
	}

	public static void main(String[] args) {
		int num=121;
		int original=num;
		int reverse = pallindrome_number(num);
		
		if (original == reverse) {
			   System.out.println("Palindrome");
		} 
		else {
		    System.out.println("Not Palindrome");
		}
			
		}
		

	
}

