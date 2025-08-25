package myproject;
import java.util.Scanner;
public class arraysearchs {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int n[] = {1,2,5,5,5,6};
		System.out.println("enter the value to be serched");
		int a = s.nextInt();
		int c = 0;
		for(int x=0 ; x < n.length ; x++)
		{
			if(n[x] == a)
			{
				c=c+1;
				if(c == 1)
				{
					System.out.println("index: "+x);
				}
			}
		}
		if(c < 1)
		    System.out.println("-1");

	}

}
