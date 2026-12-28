package method;

public class array_sum {
	static int Sum(int arr[]) {
		int sum=0;
		for(int i=0; i<arr.length; i++) {
			sum=sum+arr[i];
		}
		return sum;
	}

	public static void main(String[] args) {
		int arr[]= {10,20,30};
		int result = Sum(arr);
		System.out.println("Sum of array:"+result);
		

	}

}
