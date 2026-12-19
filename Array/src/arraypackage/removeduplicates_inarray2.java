package arraypackage;

public class removeduplicates_inarray2 {

	public static void main(String[] args) {
		int arr[]= {10,20,20,30,30};
		for(int i=0; i<arr.length; i++) {
			boolean duplicate=false;
			
			for(int j = 0; j<i; j++) {
				if (arr[i]==arr[j]) {
					duplicate=true;
					break;
				}
			}
			if (duplicate==false){
				System.out.print(arr[i]+" ");
			}
		}
		
		

	}

}
