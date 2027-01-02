package codechef;
import java.util.*;

public class largest_secondlargest {

	public static void main(String[] args) {
		    Scanner scanner = new Scanner(System.in);
	        int t = scanner.nextInt();

	        while (t-- > 0) {
	            int n = scanner.nextInt();
	            int[] a = new int[n];
	            int max=0;
	            int second=0;

	            for (int i = 0; i < n; i++) {
	                a[i] = scanner.nextInt();
	                
	                if (a[i]>max){
	                    second=max;
	                    max=a[i];
	                }else if(a[i]>second && a[i] !=max){
	                    second=a[i];
	                }
	                
	                
	            }
	            System.out.println(max+second);
	}
	}
}
	




