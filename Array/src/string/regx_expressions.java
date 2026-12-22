package string;
import java.util.regex.*;

public class regx_expressions {

	public static void main(String[] args) {
		String s="Hello123";
		//Pattern p=Pattern.compile("[0-9]+");// you can also use diff types of pattern
		Pattern p=Pattern.compile("[a-zA-Z]+");
		Matcher m=p.matcher(s);//to compare the string with pattern

		if(m.find()) {
			System.out.println("Number Found:" +m.group());
		}
		

	}

}
