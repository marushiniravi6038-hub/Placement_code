package twod_arraypackage;

public class twod_array_sampleinput {

	public static void main(String[] args) {
		int arr[][]= {{1,2,3},{4,5,6},{7,8,9}};
		for(int i=0; i<3; i++) { //row loop
			for(int j=0; j<3; j++) {// column loop
				System.out.print(arr[i][j]+" ");
				
			}
			System.out.println();
		}
		

	}

}
