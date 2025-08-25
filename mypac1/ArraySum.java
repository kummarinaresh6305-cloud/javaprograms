package mypac1;
import java.util.*;
public class ArraySum {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the length of array:");
        int i = sc.nextInt();
		int[] a = new int[i];
		int e6 = 0;
		int e7 = 0;
		int c = 0;
		System.out.println("enter array elements:");
		for(int j=0;j<i;j++)
		{
			a[j] = sc.nextInt();
		}
		for(int k=0 ; k < i ; k++)
		{
			if(a[k]==6)
			{
				c+=1;
				if(c==1)
				{
					e6=k;
				}
			}
			if(a[k]==7)
			{
				e7=k;
			}
		}
		int sum=0;
		if(e6 < e7)
		{
		for(int l=0 ; l < e6; l++)
		{
			sum += a[l];
		}
		for(int l=e7+1 ; l < i; l++)
		{
			sum += a[l];
		}
	
		}
		else
		{
			for(int l=0 ; l < i; l++)
		{
			sum += a[l];
		}
		}
		System.out.print("sum of array digits:");
		System.out.println(sum);
	}

}
