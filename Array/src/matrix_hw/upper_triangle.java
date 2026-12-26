package matrix_hw;

public class upper_triangle {

	public static void main(String[] args) {
		int arr[][]= {{1,2,3},{0,5,6},{0,0,9}};
		boolean value=true;
		for(int i=0; i<arr.length; i++) {
			for(int j=0; j<arr.length; j++) {
				if(i >j && arr[i][j] !=0) {
					value = false;
			}
				
			}
			}
		if(value == true) {
		    System.out.println("Upper Triangular Matrix");
		} else {
		    System.out.println("Not an Upper Triangular Matrix");
		}
		}
		
		
		

	}

