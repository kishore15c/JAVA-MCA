package tasks;

public class swapwithtemp {

	public static void main(String[] args) {
		int a=5, b=10;
	System.out.println("before swap: ");
	System.out.println("a: "+a);
	System.out.println("b: "+b);
	
	int temp=a;
	 a=b;
	 b=temp;
	System.out.println("After swap: ");
	System.out.println("a: "+a);
	System.out.println("b :"+b);
		
	}

}
