package mypack2;

import mypac1.*;

class c
{
	
}
class d extends c
{
	void yyy()
	{
		calculater c = new calculater();
		int e = c.add(1,2);
		System.out.println(e);
	}
}

public class calculatertest {

	public static void main(String[] args) {
		/*calculater c = new calculater();
		System.out.println(c.add(1,2));
		System.out.println(c.mul(1,2));
		System.out.println(c.sub(16,5));
		System.out.println(c.div(1,2));
		System.out.println(c.rem(3,5));
		calculater1 s = new calculater1();
		System.out.println(s.and(5,5));
		System.out.println(s.or(8,8));
		System.out.println(s.xor(2,1));
		System.out.println(s.xnor(2,1));
		System.out.println(s.not(2));*/
		d dd = new d();
		dd.yyy();	
		
	}

}
