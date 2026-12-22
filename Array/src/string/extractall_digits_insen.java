package string;

import java.util.Scanner;

public class extractall_digits_insen {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Sentence:");
		String s=sc.nextLine();
		
		String result = s.replaceAll("[^0-9]+"," ");
		System.out.println("Numbers:"+result);
		
		

	}

}
