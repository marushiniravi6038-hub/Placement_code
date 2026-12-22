package string;

import java.util.Scanner;

public class remove_duplicate_space {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String:");
		String s=sc.nextLine();
		
		String result = s.replaceAll(" +"," ");
		System.out.println("after removing duplicate spaces:"+result);
		

	}

}
