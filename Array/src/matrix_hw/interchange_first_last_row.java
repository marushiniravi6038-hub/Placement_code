package matrix_hw;

public class interchange_first_last_row {

	public static void main(String[] args) {
		int arr[][]= {{1,2,3},{4,5,6},{7,8,9}};
		for(int j=0; j<arr[0].length; j++) {
			int temp=arr[0][j];
			arr[0][j] = arr[arr.length-1][j];
		    arr[arr.length-1][j] = temp;
			
		}
		System.out.println("Matrix:");
		
		for(int i=0; i<arr.length; i++) {
			for(int j=0; j<arr[i].length; j++) {
				System.out.print(arr[i][j] +" ");
			}
			System.out.println();
		}
		
		
		
	

	}

}
