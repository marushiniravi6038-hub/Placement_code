package string_hw;
import java.util.*;
public class searchfor_particular_string {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the string:");
		String s=sc.nextLine();
		String word[]=s.split(" ");
		
		int result = s.indexOf(s);
		 {
			if(result !=-1) {
				System.out.println("String found ");
			}else {
				System.out.println("String not found");
			}
			
			
			
			
			
		}

	}

}
