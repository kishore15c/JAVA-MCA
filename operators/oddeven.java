package tasks;
import java.util.*;
public class oddeven {
	public static void main(String[]args) {
		Scanner k = new Scanner(System.in);
		System.out.println("enter num: ");
		int n = k.nextInt();
		if(n%2==0) {
			System.out.println("even "+n);
		}
		else {
			System.out.println("odd "+n);

		}
	}
}
