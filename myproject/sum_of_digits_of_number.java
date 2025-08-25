package myproject;
import java.util.Scanner;
public class sum_of_digits_of_number {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int i = sc.nextInt();
		while(i > 0)
		{
			int c = i % 10;
			System.out.print(c);
			i = i / 10;
		}
	}
}
