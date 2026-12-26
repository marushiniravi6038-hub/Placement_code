package matrix_hw;
import java.util.*;

public class identity_matrix {

	public static void main(String[] args) {
		int arr[][]= {{1,0},{0,1}};
		
		boolean identity=true;
		
        for(int i=0; i<arr.length; i++) {
        	for(int j=0; j<arr.length; j++) {
        		if( i==j && arr[i][j]!=1) {
        			identity = false;
        		}
        		if(i!=j && arr[i][j]!=0) {
        			identity = false;
        			
        		}
        		
        		}
        		
        	}
        if(identity == true) {
			System.out.println("Identity Matrix");
		}
		else{
			System.out.println("Not an identity Matrix;");
			
        }

	}

}
