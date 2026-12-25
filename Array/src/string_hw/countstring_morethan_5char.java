package string_hw;
import java.util.*;

public class countstring_morethan_5char {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string:");
		String s=sc.nextLine();
		String word[]=s.split(" ");
		int count=0;
		for(int i=0; i<word.length; i++) {
			if (word[i].length()>5) {
				count++;	
				
			}
		}
		System.out.println("Count:"+count);
		
		
		
		

	}

}
