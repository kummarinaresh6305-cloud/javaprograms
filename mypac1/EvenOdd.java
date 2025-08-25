package mypac1;
import java.util.*;
public class EvenOdd {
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
		for(int i=0 ; i<array.length ; i++)
		{
			for(int j=0 ; j<array.length-1-i ; j++)
			{
				if(array[j]%2!=0)
				{
					temp = array[j];
					array[j] = array[j+1];
					array[j+1]=temp;
				}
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
