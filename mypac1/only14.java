package mypac1;
import java.util.*;
public class only14 {
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    System.out.println("enter the length of array");
		int a = sc.nextInt();
		int[] array = new int[a];
		System.out.println("enter array elements");
		int c=0;
		for(int i=0 ; i < array.length ; i++)
		{
			array[i] = sc.nextInt();
		}
		for(int i=0 ;i< array.length ; i++)
		{
			if(array[i]==1 || array[i]==4)
			{
				c+=1;
			}
		}
		if(c==array.length)
		{
			System.out.print("True");
		}
		else
		{
			System.out.print("False");
		}
	}
}
