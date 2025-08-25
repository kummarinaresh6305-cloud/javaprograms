package myproject;

import java.util.Scanner;

public class sum_array_element {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int n = s.nextInt();
		int a[] = new int[n];
		int sum = 0;
		for(int i = 0 ; i < n ; i++)
		{
			a[i] = s.nextInt();
		}
		for(int x : a)
		{
			sum = sum + x;
		}
		System.out.println(sum);
		
	}

}
