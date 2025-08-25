package myproject;
import java.util.*;
public class array_sorts {
	public static void main(String[] args) {
		int a[] = {2,3,5,1,4};
		int l = a.length;
		int temp;
		for(int j = 0 ; j < l-1 ; j++)
		{
			for(int b=0 ; b < l-j-1 ; b++ )
			{
				if(a[b] > a[b+1])
				{
					temp = a[b];
					a[b] = a[b+1];
					a[b+1]= temp;
				}
			}  
			
		}
		System.out.println("First largest term is: "+a[l-1]);
		System.out.println("Secong largest term is: "+a[l-2]);
		System.out.println("First smallest term is: "+a[0]);
		System.out.println("Second smallest term is: "+a[1]);
	}
}





