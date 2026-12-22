package string;

public class string_buffer {

	public static void main(String[] args) {
		StringBuffer sb= new StringBuffer("Java");
		sb.append("Programming");// an object is created now i modify it using insert
		sb.insert(4, "Lamguage");
		System.out.println(sb);
		

	}

}
