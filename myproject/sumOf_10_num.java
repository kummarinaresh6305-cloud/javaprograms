package myproject;
import java.util.Scanner;

public class sumOf_10_num {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int i = 1;
		int sum = 0;
		System.out.println("enter a numbers:");
		while(i <= 10)
		{
			//System.out.println("enter a number:");
			int num = s.nextInt();
			sum += num;
			i++;
			
		}
		System.out.println("sum: "+sum);

	}

}
