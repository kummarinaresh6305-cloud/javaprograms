package myproject;
import java.util.Scanner;
public class factorial {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int n = s.nextInt();
		long f = fact(n);
		System.out.println(f);

	}
	static long fact(int n)
	{
		long f = 1;
		for(int i=1 ; i <= n ; i++)
		{
			f = f * i;
		
		}
		return f;
	}

}
