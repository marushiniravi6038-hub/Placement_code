package array;
import java.util.*;


public class high_lowest_marks {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int arr[]= {10,20,30,40,50};
		
		int highest= arr[0];
		int lowest= arr[0];
		for(int i=0; i<arr.length; i++) {
			if(arr[i]>highest) {
				highest=arr[i];		
			}
			else if(arr[i]<lowest && arr[i] !=highest) {
				lowest=arr[i];
				
			}
		}
		
		System.out.println("Highest:"+highest);
		System.out.println("Lowest:"+lowest);
		
		

	}

}
