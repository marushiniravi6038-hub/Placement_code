package string;
import java.util.regex.*;
import java.util.*;

public class password_validate {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your password:");
		String password=sc.nextLine();
		if(password.matches("?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[@#$%^&+=!]).{8,}")) {
			System.out.println("valid");
		}else {
			System.out.println("Invalid");
		}
		

	}

}
