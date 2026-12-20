package twod_arraypackage;

public class two_matrix_are_equal {

	public static void main(String[] args) {
		int arr1[][]= {{1,2},{3,4}};
		int arr2[][]= {{5,6},{7,8}};
		
		boolean equal = true;
		 if(arr1.length == arr2.length) {

	            if(arr1[0].length == arr2[0].length) {

	                for(int i = 0; i < arr1.length; i++) {

	                    for(int j = 0; j < arr1[i].length; j++) {

	                        if(arr1[i][j] != arr2[i][j]) {
	                            equal=false;
	                        }

	                    }
	                }

	                if(equal == true) {
	                    System.out.println("Matrices are Equal");
	                } else {
	                    System.out.println("Matrices are Not Equal");
	                }

	            } else {
	                System.out.println("Matrices are Not Equal");
	            }

	        } else {
	            System.out.println("Matrices are Not Equal");
	        }

	    }
	}

	        