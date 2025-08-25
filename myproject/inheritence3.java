package myproject;

class basee{
	int a;
	int b;
	basee(int a, int b)
	{
		this.a = a;
		this.b = b;
	}
	basee(){}
	void display()
	{
		System.out.println("a: "+ a +" "+ "b:" + b);
	}
	
}
class derivedd extends basee{	
	int k;
	derivedd(int k)
	{
		super(3,4);
		this.k = k;
	}
	derivedd(int a,int b,int k)
	{
		super(a,b);
		this.k = k;
	}
	
	void display()
	{
		super.display();
		System.out.println("k: "+k);
	}
}
public class inheritence3 {

	public static void main(String[] args) {
		basee b = new basee(1,2);
		b.display();
		derivedd d = new derivedd(3);
		d.display();
		derivedd d1 = new derivedd(10,20,30);
		d1.display();
		

	}

}
