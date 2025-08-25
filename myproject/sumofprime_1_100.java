package myproject;

import java.util.Scanner;

public class sumofprime_1_100 {
	public static void main(String[] args) {
		for(int j =1 ; j <= 99 ; j++)
		{
			int c = 0;
			for(int i=1 ; i <= j ; i++)
			{
				if(j % i == 0)
				{
					c += 1;
				}
			}
			if(c == 2)
			{
				System.out.println(j);
				
			}
		}
	}
}
