package myproject;

import java.util.Scanner;

public class big_of_10 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int i = 1;
		int big = 0;
		//System.out.println("enter a numbers:");
		while(i <= 10)
		{
			System.out.println("enter a number:");
			int num = s.nextInt();
			big = (big > num) ? big : num;
			//System.out.println("big: "+big);
			i++;
			
		}
		System.out.println("big: "+big);


	}

}
