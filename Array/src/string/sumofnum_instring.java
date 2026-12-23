package string;

public class sumofnum_instring {

	public static void main(String[] args) {
		int sum=0;
		String s="hello123";
		String num="";
		for(int i=0; i<s.length(); i++) {
			char ch=s.charAt(i);
			
			if(ch >='0' && ch <='9') {
				num=num+ch;
			}else if(s!=num){
				
			}
		}
		

	}

}
