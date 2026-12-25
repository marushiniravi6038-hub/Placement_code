package string_hw;

import java.util.Scanner;

public class count_pallindrome_string {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string:");
		String s=sc.nextLine();
		int count=0;
		String rev="";
		
		String word[]=s.split(" ");
		
		for(int i= s.length()-1; i>=0; i--) {
			rev=rev+s.charAt(i);
			
		}
		
		if(s.equals(rev)) {
			System.out.println("Pallindrome");
		}
		else {
			System.out.println("Not a Pallindrome");
		}
		

	}

}
