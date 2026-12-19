package arraypackage;

public class leftrotation_inarray {

	public static void main(String[] args) {
		int arr[]= {1,2,3,4,5};
		int n=arr.length;
		int k=2;
		for (int r=1; r<=k; r++) { //rptation loop
			int first=arr[0];
			for(int i=0; i<n-1; i++) {//shift left the elements
				arr[i]=arr[i+1];
				
			}
			arr[n-1]=first; //place elements at the end
		}
		for(int i=0; i<n; i++) {
			System.out.print(arr[i]+" ");
			
			
		}
		
		

	}

}
