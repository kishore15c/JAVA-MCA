package tasks;
import java.util.*;
public class positivenegative {
	public static void main(String[]args) {
		System.out.println("Enter the number: ");
		Scanner in = new Scanner(System.in);
		int n = in.nextInt();
		
		if(n>0) {
			System.out.println("positive: "+ n);
		}
		else if(n<0) {
			System.out.println("negative: "+ n);

		}
		else {
			System.out.println("zero: "+ n);

		}
		
	}
}
