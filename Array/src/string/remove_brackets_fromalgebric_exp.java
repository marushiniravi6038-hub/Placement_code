package string;
import java.util.*;

public class remove_brackets_fromalgebric_exp {

	public static void main(String[] args) {
		String s="(a+b)*(c-d)";
		String result= s.replaceAll("[(){}\\[\\]]", "");
		
		System.out.println("Removing Spaces:" +result);

		}
		

	}


