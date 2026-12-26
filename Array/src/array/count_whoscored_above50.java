package array;

public class count_whoscored_above50 {

	public static void main(String[] args) {
		int arr[]= {10,20,30,40,50,60};
		int count=0;
		for(int i=0; i<arr.length; i++) {
			if(arr[i]>50) {
				count++;
				
			}
		}
		System.out.println("Greater than 50:"+count);
		

	}

}
