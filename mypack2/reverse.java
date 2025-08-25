package mypack2;
import java.util.*;
class qqq
{
	void ppp(String s)
	{
		String[] st = s.split(" ");
		for(String x : st)
		{
			//System.out.println(x);
			for(int i=(x.length()-1) ;i >= 0 ; i--)
			{
				System.out.print(x.charAt(i));
			}
			System.out.print(" ");
		}
	}
}
public class reverse {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		qqq r = new qqq();
		r.ppp(s);
	}

}
