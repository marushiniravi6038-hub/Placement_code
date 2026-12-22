package string;
import java.util.*;
import java.util.Arrays;

public class anagram {

	public static void main(String[] args) {
		String s1="listen";
		String s2="silent";
		char a[]=s1.toCharArray();
		char b[]=s2.toCharArray();
		Arrays.sort(a);//eilnst
		Arrays.sort(b);//eilnst
		System.out.println(Arrays.equals(a,b));//(my new method)
		//if(Arrays.equals(a, b)) { (mam method)
			//System.out.println("Anagram");
		//}else {
			//System.out.println("Not Anagram");
		
		}

	}

