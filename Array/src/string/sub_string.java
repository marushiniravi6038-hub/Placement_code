package string;

public class sub_string {

	public static void main(String[] args) {
		//String s="Marushini";
		//System.out.println(s.substring(4));
		//System.out.println(s.substring(0,7));
		//System.out.println(s.indexOf("rus"));// to display the index of the particular letters or word
		String s="Java,Python,SQL";// index 0 is java, index 1 is python and index 2 is sql(bcoz it is stored as arr)
		String arr[]=s.split(",");
		for(int i=0; i<arr.length; i++) {
			System.out.println(arr[i]);
		}
	}

}
