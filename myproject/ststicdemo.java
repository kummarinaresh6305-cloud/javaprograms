package myproject;

class myclass
{
	int m;//instences
	static int n;
	void ppp()
	{
		m = 10;
		n = 20;
	}
	static void qqq()
	{
		//m = 30;
		n = 30;
	}
	void display()
	{
		System.out.println(m+" "+n);
	}
}
public class ststicdemo {

	public static void main(String[] args) {
		myclass c = new myclass();
		c.ppp();
		c.display();
		myclass c1 = new myclass();
		//c1.qqq();
		c1.display();
		c1.qqq();
		c.display();
		c1.display();
		myclass.n = 50;
		c.display();
		c1.display();
	}

}
