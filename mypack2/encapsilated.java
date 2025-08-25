package mypack2;

import java.io.InputStream;

class age
{
	private int age;
	age(int a)
	{
		if(a>=18 && a<=60)
		{
			age = a;
			System.out.println(age);
			
		}
		else
		{
			System.out.println("Invalid age");
		}
	}
}

public class encapsilated {

	public static void main(String[] args) {
		age s = new age(18);
		//System.out.println((int)(Math.random()*10));
		
		

	}

}
