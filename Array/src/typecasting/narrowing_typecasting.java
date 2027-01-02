package typecasting;
import java.util.*;

public class narrowing_typecasting { //converts larger data type into smallest data type (like double into int)

	public static void main(String[] args) {
		double a=10.75;
		float c= 10.7f;
		int b= (int) a;
		int d=(int) c;
		System.out.println(b);
		System.out.println(d);
		

	}

}
