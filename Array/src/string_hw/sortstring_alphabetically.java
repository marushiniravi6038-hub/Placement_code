package string_hw;
import java.util.*;

import java.util.Scanner;

public class sortstring_alphabetically {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the string:");
		String s=sc.nextLine();
		String word[]= s.split(" ");
		Arrays.sort(word);
		for(int i=0; i<word.length;i++) {
			System.out.println(word[i]);
		}

	}

}
