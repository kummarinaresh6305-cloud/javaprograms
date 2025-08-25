package mypack2;
//private
class outer
{
	int x = 100;
	int s = 19;

	class inner
	{
		private void ppp()
		{
			System.out.println(x);
		}
		
	}
	void qqq()
	{
		inner ot = new inner();
		ot.ppp();
	}
}
public class innerdemo {

	public static void main(String[] args) {
		outer ot = new outer();
		ot.qqq();
		outer sc = new outer();
		System.out.println(sc.s);
		
	}

}
