package mypack2;
interface i1
{
	int m = 20;
	void run();
	void walk();
}
interface i2
{
	int n = 30;
	void play();
	void eat();
}
interface i4 extends i1,i2
{
	void read();
	default void hellow()
	{
		System.out.println("hello world");
	}
	static void cat()
	{
		System.out.println("cat is cute");
	}
	private void dog()
	{
		System.out.println("dog is barking");
	}
}

class c1 implements i1,i2,i4
{
	public void run()
	{
		System.out.println("running is good");
	}
	public void walk()
	{
		System.out.println("walking is good");
	}
	public void play()
	{
		System.out.println("playing is good");
	}
	public void eat()
	{
		System.out.println("eating is good");
	}
	public void read()
	{
		System.out.println("reading is good");
	}
	void sleep()
	{
		System.out.println("sleping is good");
	}
}

public class interfacedemo {

	public static void main(String[] args) {
		c1 c = new c1();
		c.sleep();
		c.run();
		c.walk();
		c.play();
		c.eat();
		c.read();
		System.out.println(c.m);
		System.out.println(c.n);
		c.hellow();
		//c.cat();
		//c.dog();
		

	}

}
