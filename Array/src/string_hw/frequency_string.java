package string_hw;

import java.util.Scanner;

public class frequency_string {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string:");
		String s=sc.nextLine();
		int count =0;
		String word[]=s.split(" ");
		for(int i=0; i<word.length; i++) {
			int frequency = 0;
			for(int j=0; j<word.length; j++) {
				if(word[i].equals(word[j])) {
					frequency++;
					
				}
			}
			System.out.println(word[i] +" : " + frequency);
		}
		

	}

}
