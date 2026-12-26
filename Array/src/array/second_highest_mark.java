package array;

public class second_highest_mark {

	public static void main(String[] args) {
		int arr[]= {10,20,30,40,50};
		int highest=0;
		int second=0;
		for(int i=0; i<arr.length; i++) {
			if(arr[i]>highest) {
				second=highest;
				highest=arr[i];
				
			}else if(arr[i]>second) {
				second=arr[i];
			}
		}
		System.out.println("Second highest:"+second);
		

	}

}
