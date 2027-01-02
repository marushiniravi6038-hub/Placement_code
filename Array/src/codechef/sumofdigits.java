package codechef;
import java.util.*;
import java.util.Scanner;

public class sumofdigits {

	public static void main(String[] args) {
		Scanner scanner =new Scanner(System.in);
		int t= scanner.nextInt();
		while (t-- > 0) {
	        int n=scanner.nextInt();
	        int sum=0;
	        while(n>0) {
	        	int digit= n % 10;
	        	sum = sum +digit;
	        	n = n/10;
	        }
	        System.out.println(sum);	
	}
		scanner.close();

}
}
