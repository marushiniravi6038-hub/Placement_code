package string;

public class checkstring_con_onlycharacter {

	public static void main(String[] args) {
		String s="Maru";
		if(s.matches("[a-zA-Z]+")) {
			System.out.println("Only Alpha");
		}else {
			System.out.println("Invalid");
		}
		

	}

}
