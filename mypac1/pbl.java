package mypac1;
import java.util.*;
public class pbl {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("input");
		String s = sc.next();
		int a = 0;
		int x=0 ;
		while( x <= s.length()-1)
		{
			if(s.charAt(x) > '0' && s.charAt(x) < '9')
			{
				a = a + 1;
			}
			x++;
		}
		int c = 0;
		if(a == s.length())
		{
		int i=0;
		while(i < (s.length()-1)/2)
		{
			if(s.charAt(i) == s.charAt(s.length()-1-i))
					{
				         c = c + 1;
					}
			i++;
		}
		if(c == (s.length()-1)/2)
		{
			System.out.print("palindrome");
		}
		else
		{
			System.out.print("not a palindrome");
		}
		}
	}
}
