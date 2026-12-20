package numbers;
import java.util.Scanner;

public class print_digitswithspace {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a number:");
		String num=sc.nextLine();
		
		for(int i=0; i<num.length(); i++) {
			System.out.print(num.charAt(i)+ " ");
		
		}
		

	}

}
