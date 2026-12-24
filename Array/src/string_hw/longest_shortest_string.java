package string_hw;
import java.util.*;

public class longest_shortest_string {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string:");
		String s=sc.nextLine();
		String word[]=s.split(" ");
		String longest = word[0];
		String shortest= word[0];
		
		
		for(int i=1; i<word.length;i++) {
			if(word[i].length() > longest.length()) {
				longest = word[i];
				}
			if(word[i].length() < shortest.length()) {
				shortest = word[i];
				
			}
		}
		System.out.println("longest:"+longest);
		System.out.println("shortest:"+ shortest);	

	}

}
