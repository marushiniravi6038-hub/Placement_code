package string_hw;
import java.util.*;

public class countstring_ending_with_par_char {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string:");
		String s=sc.nextLine();
		int count=0;
		String word[]=s.split(" ");
		for(int i=0; i<word.length; i++) {
			char ch = word[i].charAt(word[i].length()-1);
			if(ch == 'o') {
				count++;
			}
			
		}
		System.out.println("Count:"+count);
		
		

	}

}
