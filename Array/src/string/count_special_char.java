package string;

import java.util.Scanner;

public class count_special_char {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a string:");
		
		String s=sc.nextLine();
		int count=0;
		for(int i=0; i<s.length(); i++) {
			char ch=s.charAt(i);
			if(String.valueOf(ch).matches("[^a-zA-Z0-9 ]")) {
				count++;
				
			}
			
		}
		System.out.println(count);		
		
		

	}

}
