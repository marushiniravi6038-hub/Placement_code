package arraypackage;

public class removeduplicates_inarray {

	public static void main(String[] args) {
		int arr[]= {10,20,20,30,30};
		for(int i=0; i<arr.length; i++) {
			int count =0;
			
			for(int j = 0; j<i; j++) {
				if (arr[i]==arr[j]) {
					count++;
					break;
				}
			}
			if (count==0){
				System.out.print(arr[i]+" ");
			}
		}
		
		

	}

}
