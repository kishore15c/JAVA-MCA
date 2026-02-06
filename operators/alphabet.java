package tasks;
import java.util.*;
public class alphabet {
public static void main(String[]args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the char: ");
	char ch = sc.next().charAt(0);
	if((ch>='a'&&ch<='z')||(ch>='A'&&ch<='Z')) {
		System.out.println("its an alphabet: "+ch);
	}
	else {
		System.out.println("its not an alphabet: "+ch);
		}
   	}
}
