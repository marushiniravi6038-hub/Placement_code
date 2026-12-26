package array;

public class calculate_average {

	public static void main(String[] args) {
		int arr[]= {10,20,30};
		int sum=0;
		
		for(int i=0; i<arr.length; i++) {
			sum=sum+arr[i];
		}
		int average=sum/arr.length;
		System.out.println("Average:"+average);
		
		

	}

}
