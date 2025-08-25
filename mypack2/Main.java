package mypack2;
import java.util.*;
public class Main {
    public static int add(int[] a){
      int[] num = a;
      int c=0;
      int sum = 0;
      for(int i =0 ; i < num.length ; i++)
      {
    	if(num[i] < 0)
    	{
    		return -1;
    	}
        if(num[i]%2 != 0)
        {
          sum += num[i];
          c++;
        }
      }
      if(c>0)
      {
        return sum;
      }
      else{
         return -1;
      }
    }
    public static void main(String[] args) {
      Scanner sc =new Scanner(System.in);
      System.out.print("Enter the length of array: ");
      int a = sc.nextInt();
      int[] num = new int[a];
      System.out.print("Enter array elements: ");
      for(int i=0;i<num.length;i++)
      {
        num[i] = sc.nextInt();
      }
      int s = add(num);
      System.out.println(s);
  }
}