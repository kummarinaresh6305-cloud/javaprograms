package myproject;
import java.util.Scanner;
public class sum_of_factorial {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int n = s.nextInt();
		long sum = 0;
		for(int j = 1 ; j <= n ; j++)
		{
			long f = 1;
			for(int i=1 ; i <= j ; i++)
			{
				f = f * i;
			}
			sum +=f;
		}
		System.out.println(sum);

	}

}
