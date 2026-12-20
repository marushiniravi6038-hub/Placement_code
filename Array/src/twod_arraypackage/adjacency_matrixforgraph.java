package twod_arraypackage;

public class adjacency_matrixforgraph {

	public static void main(String[] args) {
		int arr[][]= {{0,1,1,0},{1,0,1,0},{1,1,0,0},{0,0,0,0}};
		
		for(int i=0; i<arr.length; i++) {
			for(int j=0; j<arr.length; j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		

	}

}
