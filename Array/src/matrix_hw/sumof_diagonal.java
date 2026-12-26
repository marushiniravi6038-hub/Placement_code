package matrix_hw;

public class sumof_diagonal {

	public static void main(String[] args) {
		int arr[][]= {{1,2},{3,4}};
		int left=0;
		int right=0;
		for(int i=0; i<2; i++) {
			left = left+arr[i][i];
			right = right+arr[i][1-i];// bcoz the matrix is 2 cross 2 so it is 1-i bcox its index is 0 and 1 only 
		}
		System.out.println("Left Diagonal sum:"+left);
		System.out.println("Right Diagonal sum:"+right);
	}

}
