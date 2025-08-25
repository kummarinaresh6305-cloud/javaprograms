package myproject;
import java.util.Scanner;
public class curr_bal{
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int bal,amt,ch;
		System.out.println("enter current balence");
		bal = s.nextInt();
		do
		{
			System.out.println("1.Deposir");
			System.out.println("2.Withdraw");
			System.out.println("3.Display balence");
			System.out.println("4.Exit");
			System.out.println("enter your choice");
			ch = s.nextInt();
			switch(ch)
			{
			case 1:
			{
				System.out.println("enter amount to deposit");
				amt = s.nextInt();
				bal += amt;
				break;
			}
			case 2:
			{
				System.out.println("enter amount to Withdraw");
				amt = s.nextInt();
				if(bal < amt)
					System.out.println("insufficient balence");
				else 
				    bal -= amt;
				break;
			}
			case 3:
			{
				System.out.println(bal);
			}
			case 4:
				System.out.println("thank you for banking");
			default:System.out.println("invalid choice");	
			}
		}while(ch != 4);
		

	}

}
