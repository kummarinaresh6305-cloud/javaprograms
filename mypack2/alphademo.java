package mypack2;
import java.util.*;
class vowel
{
	vowel(String s)
	{
		int c = 0;
		int d = 0;
		for(int x=0 ; x < s.length(); x++)
		{
			if(s.charAt(x)=='A'||s.charAt(x)=='E'||s.charAt(x)=='I'||s.charAt(x)=='O'||s.charAt(x)=='U')
			{
				c = c + 1;
			}
			else if(s.charAt(x)=='a'||s.charAt(x)=='e'||s.charAt(x)=='i'||s.charAt(x)=='o'||s.charAt(x)=='u')
			{
				c = c + 1;
			}
			else if(s.charAt(x) != ' ')
			{
				d = d+1;
			}
		}
		
        System.out.println(c);
        System.out.println(d);
        
        
	}
	vowel(){}
	
}
class word extends vowel
{
	word(String s)
	{
		super(s);
		int c = 0;
		String[] g = s.split(" ");
		for(String x : g)
		{
			c = c + 1;
		}
		System.out.println(c);
	}
}

public class alphademo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("input");
		String s = sc.nextLine();
		//vowel v = new vowel(s);
		//v.ppp(s);
		vowel w = new word(s);
		//w.ppp(s);
		
		
		

	}

}
