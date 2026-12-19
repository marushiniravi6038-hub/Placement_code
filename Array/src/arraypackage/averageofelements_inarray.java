package arraypackage;

public class averageofelements_inarray {

	public static void main(String[] args) {
		int arr[]= {10,20,30,40,50};
		int sum=0;
		
		for(int i=0;i<arr.length;i++) {
			sum = sum+arr[i];
		}
		int average =  sum/ arr.length;//double average=(double) sum/arr.lrngth;(can also use double)
		
		System.out.println("Sun: "+ sum);//necessary you can use sum if not do need to use
		System.out.println("Average: "+average);	

	}

}
