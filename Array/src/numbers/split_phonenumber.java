package numbers;
import java.util.Scanner;

public class split_phonenumber {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter the number:");
		String str =sc.nextLine();
		
		
		
		for(int i=0; i<str.length(); i++) {
			System.out.print(str.charAt(i));
			
			if(i==2) {
				System.out.print("-");
				
			}
			if(i==5) {
				System.out.print("-");
			}
		}
		
	
		

	}

}
