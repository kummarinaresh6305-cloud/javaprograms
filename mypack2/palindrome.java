package mypack2;
import java.util.*;
class pall
{
	void ppp(String s)
	{
		int c = 0;
		for(int i=0;i < (s.length()-1)/2 ; i++)
		{
			if(s.charAt(i) == s.charAt(s.length()-1-i))
					{
				         c = c + 1;
					}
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
public class palindrome {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("input");
		String s = sc.next();
		pall p = new pall();
		p.ppp(s);

		
	}

}
