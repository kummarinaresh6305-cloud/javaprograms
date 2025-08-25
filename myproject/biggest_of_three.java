package myproject;
import java.util.Scanner;
public class biggest_of_three{

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("enter n1:");
		int n1 = s.nextInt();
		System.out.println("enter n2:");
		int n2 = s.nextInt();
		System.out.println("enter n3:");
		int n3 = s.nextInt();
		if(n1 > n2 && n1 > n3)
		{
			System.out.println("bigger:"+n1);
		}
		else if(n2 > n1 && n2 > n3)
		{
			System.out.println("bigger:"+n2);
		}
		else
		{
			System.out.println("bigger:"+n3);
		}
	}

}
