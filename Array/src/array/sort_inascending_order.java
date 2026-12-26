package array;
import java.util.*;

public class sort_inascending_order {

	public static void main(String[] args) {
		int arr[]= {20,30,20,40};
		for(int i=0; i<arr.length; i++) {
			for(int j=0; j<arr.length; j++) {
				if(arr[i]<arr[j]) {
					int temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
					
				}
			}
			
			}
		
	    System.out.println("Ascending order:");
		for(int i=0; i<arr.length; i++) {
			System.out.println(arr[i]+" ");
			
		}
		

	}

}
