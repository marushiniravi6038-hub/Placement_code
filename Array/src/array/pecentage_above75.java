package array;

public class pecentage_above75 {

	public static void main(String[] args) {
		int arr[]= {10,80,90};
		int count=0;
		for(int i=0; i<arr.length; i++) {
			if(arr[i]>75) {      //per=count/total no of stud *100
				count++;
			}
		}
		System.out.println("Percentage above 75:"+count);

	}

}
