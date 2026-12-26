package matrix_hw;

public class lower_triangular_matrix {
	public static void main(String[] args) {
		int arr[][]= {{1,0,0},{4,5,0},{7,0,9}};
		boolean value=true;
		for(int i=0; i<arr.length; i++) {
			for(int j=0; j<arr.length; j++) {
				if(i <j && arr[i][j] !=0) {
					value = false;
			}
				
			}
			}
		if(value == true) {
		    System.out.println("Lower Triangular Matrix");
		} else {
		    System.out.println("Not an Lower Triangular Matrix");
		}
		}
	
				
				
				




	

}
