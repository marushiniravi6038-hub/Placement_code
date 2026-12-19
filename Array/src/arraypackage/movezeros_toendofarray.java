package arraypackage;

public class movezeros_toendofarray {

	public static void main(String[] args) {
		int arr[]= {0,5,0,3,8,0,2};
		int j=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]!=0) {
				int temp=arr[i];//temp=5
				arr[i]=arr[j];//arr[1]=arr[0]
				arr[j]=temp;//arr[0]=5(temp)
				j++;//increment j value now j=1
			}
		}
		for(int i=0; i<arr.length;i++) {
			System.out.println(arr[i]+"");
		}

	}

}
