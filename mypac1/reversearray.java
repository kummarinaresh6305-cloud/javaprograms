package mypac1;
import java.util.*;
public class reversearray {
	public static void main(String[] args) {
	     Scanner sc = new Scanner(System.in);
	     int[][] array = new int[2][2];
	     for(int i=0 ; i < array.length ; i++)
	     {
	    	 for(int j=0 ;j<array.length ; j++)
	    	 {
	    		 array[i][j] = sc.nextInt();
	    	 }
	     }
	     
	     for(int i=array.length-1 ; i >= 0 ; i--)
	     {
	    	 System.out.print("[");
	    	 for(int j=array.length-1 ;j >= 0 ; j--)
	    	 {
	    		 if(j==array.length-1)
	    		    System.out.print(array[i][j]);
	    		 else
	    			 System.out.print(array[i][j]+"]");
	    	 }
	    	 System.out.println("");
	     }
	 }
}
