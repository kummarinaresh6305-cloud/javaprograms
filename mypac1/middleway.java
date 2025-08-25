package mypac1;
import java.util.*;
public class middleway {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
	    int[] array1 = new int[3];
	    int[] array2 = new int[3];
	    System.out.println("enter array1 elements");
	    for(int i=0 ; i < array1.length ; i++)
		{
			array1[i] = sc.nextInt();
		}
	    System.out.println("enter array2 elements");
	    for(int i=0 ; i < array2.length ; i++)
		{
			array2[i] = sc.nextInt();
		}
	    int[] array3 = new int[2];
	    array3[0] = array1[1];
	    array3[1] = array2[1];
	    System.out.print("[");
		for(int i=0 ;i< array3.length ; i++)
		{
			if(i==array3.length-1)
			{
				System.out.print(array3[i]+"]");
			}
			else
			{
				System.out.print(array3[i]+",");
			}
		}
	}
}
