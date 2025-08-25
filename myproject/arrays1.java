package myproject;
import java.util.Scanner;
public class arrays1 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("enter a value");
        int n = s.nextInt();
		int a[] = new int[n];
		for(int i = 0 ; i < n ; i++)
		{
			System.out.println("enter "+ (i+1) + " number");
			a[i] = s.nextInt();
		}
		for(int j = 0 ; j < n ; j++)
		{
			System.out.println(a[j]+" ");
		}
		System.out.println("");
		for(int k : a)
			System.out.println(k);
       s.close();
	}

}
