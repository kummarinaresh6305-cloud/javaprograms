package mypac1;
import java.util.*;
public class remove_10 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the length of array");
		int a = sc.nextInt();
		int[] array = new int[a];
		System.out.println("enter array elements");
		int temp;
		for(int i=0 ; i < array.length ; i++)
		{
			array[i] = sc.nextInt();
		}
		for(int j=0 ; j < array.length ; j++)
		{
			for(int k=0 ; k < array.length-1-j ; k++)
			{
				if(array[k] == 10)
				{
				    temp = array[k];
				    array[k] = array[k+1];
				    array[k+1] = temp;
				}
			}
		}
		for(int k=0 ; k < array.length; k++)
		{
			if(array[k] == 10)
			{
			    array[k]=0;
			}
		}
		System.out.print("{");
		for(int i=0 ;i< array.length ; i++)
		{
			if(i==array.length-1)
			{
				System.out.print(array[i]+"}");
			}
			else
			{
				System.out.print(array[i]+",");
			}
		}
	}
}
