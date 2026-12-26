package matrix_hw;

public class diagonal_matrix {

	public static void main(String[] args) {
int arr[][]= {{1,0},{0,1}};
		
		boolean identity=true;
		
        for(int i=0; i<arr.length; i++) {
        	for(int j=0; j<arr.length; j++) {
        		if( i==j && arr[i][j]!=1) {
        			identity = false;
        		}
        		
        		}
        		
        	}
        if(identity == true) {
			System.out.println("Diagonal Matrix");
		}
		else{
			System.out.println("Not an diagonal Matrix;");
			
        }

		

	}

}
