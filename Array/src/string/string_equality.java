package string;

public class string_equality {

	public static void main(String[] args) {
		String s1=new String("java");
		String s2=new String("java");
		System.out.println(s1==s2);// check the reference which is(s1,s2) of both string that why it is false
		System.out.println(s1.equals(s2));// does both string contains same value (s1=java; s2=java)
		

	}

}
