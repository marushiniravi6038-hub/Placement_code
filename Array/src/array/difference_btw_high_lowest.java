package array;

public class difference_btw_high_lowest {

	public static void main(String[] args) {
		int arr[]= {10,20,30};
		int highest=arr[0];
		int lowest=arr[0];
	
		for(int i=0; i<arr.length; i++) {
			if (arr[i]>highest) {
				highest = arr[i];
			}
			if (arr[i]<lowest){
				lowest = arr[i];
			}
			int difference=highest-lowest;
			{
				System.out.println("Diffrence:"+difference);
			}
			
		}
		

	} 

}
