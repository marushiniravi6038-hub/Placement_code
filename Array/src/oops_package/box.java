package oops_package;

public class box {
	int length;
    int breadth;
    int height;
    
    box() {
    	length = 1;
        breadth = 1;
        height = 1;
    	
    }
    
    box(int side){
    	length = side;
        breadth = side;
        height = side;
    	
    }
    box(int l, int b, int h){
    	length = l;
        breadth = b;
        height = h;
    	
    }
    
    void display() {
    	int volume= length*breadth*height;
    	System.out.println("Volume: " + volume);
    	
    }
	

	public static void main(String[] args) {
		box b1 = new box();
		box b2 = new box(5);
		box b3 = new box(10, 5, 2);
		b1.display();
		b2.display();
		b3.display();

	}

}
