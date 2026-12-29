package oops_package;

class Counter {
	static int count = 0;
	 Counter() {
		 count++;
	    }
}

   

public class counter {

	public static void main(String[] args) {
		
		Counter c1 = new Counter();
        Counter c2 = new Counter();
        Counter c3 = new Counter();

        System.out.println("Total objects: " + Counter.count);
		
		
		

	}

}
