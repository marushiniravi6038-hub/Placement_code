package twod_arraypackage;

public class matrixtranspose {

	public static void main(String[] args) {
		int arr[][]= {{1,2},{3,4},{1,3},{2,4}};
		for(int i=0; i<2; i++) { //row loop
			for(int j=0; j<4; j++) {// column loop
				System.out.print(arr[j][i]+" ");
				
			}
			System.out.println();
		}
		

	}

}
