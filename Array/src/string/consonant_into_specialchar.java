package string;

public class consonant_into_specialchar {

	public static void main(String[] args) {
		
		String s="hello";
		String result=s.replaceAll("[hll]","#");//(["^aeiouAEIOU"]),"#" TO CONVERT VOWELS INTO #
		System.out.println(result);

	}

}
