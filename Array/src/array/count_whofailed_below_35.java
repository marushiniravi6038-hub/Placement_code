package array;

public class count_whofailed_below_35 {

	public static void main(String[] args) {
		int arr[]= {10,20,30,35,40};
		int count=0;
		for(int i=0; i<arr.length; i++) {
			if(arr[i]<35) {
				count++;
			}
		}
		System.out.println("Lesser than 35:"+count);
		

	}

}
