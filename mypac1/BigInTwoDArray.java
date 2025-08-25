package mypac1;
import java.util.*;
public class BigInTwoDArray {
	public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int[][] array = new int[3][3];
       int c = 0;
       for(int i=0 ; i < array.length ; i++)
       {
    	   for(int j=0 ; j < array.length ; j++)
    	   {
    		   array[i][j] = sc.nextInt();
    	   }
       }
       System.out.println("The given array is:");
       for(int i=0 ; i < array.length ; i++)
       {
    	   System.out.print("[");
    	   for(int j=0 ; j < array.length ; j++)
    	   {
    		   System.out.print(array[i][j]+" ");
    	   }
    	   System.out.print("]");
    	   System.out.println(" ");
    	   
       }
       for(int i=0 ; i < array.length ; i++)
       {
    	   for(int j=0 ; j < array.length ; j++)
    	   {
    		   if(array[i][j] > c)
    		   {
    			   c =array[i][j];
    		   }
    	   }
       }
       System.out.println("The biggest number in the given array is: "+c);
	}
}
