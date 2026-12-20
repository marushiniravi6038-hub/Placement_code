package twod_arraypackage;

public class sumofdiagonals_ofmatrix {

	public static void main(String[] args) {
		int arr[][]= {{1,2,3},{4,5,6},{7,8,9}};
		int left =0;
		int right =0;
		int n=3;// can use this or just leave
		
		for(int i=0; i<3; i++) {
			left = left+arr[i][i];
			right = right+arr[i][n-1-i];// can use this or use [2-i]		
		}
		System.out.println("Left Diagonal sum:"+left);
		System.out.println("Right Diagonal sum:"+right);

	}

}
