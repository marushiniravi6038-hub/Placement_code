package string;
import java.util.regex.*;
import java.util.*;

import java.util.Scanner;

public class validate_email {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter email:");
		String email=sc.nextLine();
		if(email.matches("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")){
			System.out.println("Valid Email Address");
			
		}else {
			System.out.println("Invalid");
			
		}
		
		}		

	}

