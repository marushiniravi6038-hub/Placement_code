package matrix_hw;

public class sumof_boundary_element {

	public static void main(String[] args) {
		int arr[][]= {{1,2},{3,4},{5,6}};
		int sum=0;
		for(int i=0; i<arr.length; i++) {
			for(int j=0; j<arr[i].length; j++) {
			if( i==0|| i==arr.length-1 || j==0 || j==arr[i].length-1) {
				sum= sum+arr[i][j];			
			}
				
				
			}
			
		}
		
		System.out.println("Boundary Matrix:"+sum);
		
		
		

	}

}
