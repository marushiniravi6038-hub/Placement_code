package arraypackage;

public class thirdlargestelement {

	public static void main(String[] args) {
		
				int arr[] = {10,20,30,40,50};
				int max=0;
				int second=0;
				int third=0;
				for(int i=0; i<arr.length; i++) {
					if(arr[i]>max) {
						third=second;
						second=max;
						max=arr[i];
					}else if(arr[i]>second) {
						third=second;
						second=arr[i];
					}
				}
				System.out.println(third);
				
				

			}

		}


