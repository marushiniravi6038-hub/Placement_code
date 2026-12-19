package arraypackage;

public class moveallzerosto_beggining {

	public static void main(String[] args) {
		int arr[]= {0,5,0,3,8,0,2};
		int j=arr.length-1;
		for(int i=arr.length-1;i>=0; i--) {
			if(arr[i]!=0) {
				int temp=arr[i];//
				arr[i]=arr[j];//
				arr[j]=temp;//
				j--;//decrement j value 
			}
		}
		for(int i=0; i<arr.length;i++) {
			System.out.println(arr[i]+"");
		}

		

	}

}
