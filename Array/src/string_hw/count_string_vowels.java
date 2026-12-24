package string_hw;
import java.util.*;

public class count_string_vowels {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the string:");
		String s=sc.nextLine();
		int count=0;
		
		String word[]=s.split(" ");
		for(int i=0; i< word.length; i++) {
			char ch = word[i].charAt(0);
			if(ch =='a'|| ch =='e'|| ch =='i'|| ch =='o'|| ch =='u'||ch =='A'||ch =='E'|| ch =='I'|| ch =='O'|| ch =='U') {
				count++;
			}
		}
		System.out.println("Count:" +count);
	
		

	}

}
