package string_hw;
import java.util.*;

public class duplicate_string {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string:");
		String s=sc.nextLine();
		String word[]=s.split(" ");
		String result="";
		for(int i=0; i<word.length; i++) {
			if(result.indexOf(word[i]) == -1) {
				result=result+word[i]+" ";
			}
			
			
		}
		System.out.println(result);

	}

}
