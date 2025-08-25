package myproject;
class base
{
	int a;
	int b;
	void setInput(int a, int b)
	{
		this.a = a;
		this.b = b;
	}
	void display()
	{
		System.out.println("a: "+ a +" "+ "b:" + b);
	}
}
class derived extends base
{
	int k ;
	void inputk(int k)
	{
		this.k = k;
	}
	void display()
	{
		System.out.println("k: "+k+" "+ "a: "+a +" "+ "b:" + b);
	}
}
public class inheritence2 {

	public static void main(String[] args) {
		base c = new base();
		c.setInput(1, 3);
		c.display();
		derived d = new derived();
		d.setInput(2,3);
		d.inputk(4);
		d.display();

	}

}
