package myproject;
import java.util.Scanner;

public class switch1 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("enter n1:");
		int n1 = s.nextInt();
		System.out.println("enter 2:");
		int n2 = s.nextInt();
		System.out.println("enter your choice from below:");
		System.out.println("Addition          => 1");
		System.out.println("Subtraction       => 2");
		System.out.println("multiplication    => 3");
		System.out.println("division quocient => 4");
		System.out.println("division reminder => 5");
		int choice = s.nextInt();
		switch(choice)
		{
		case 1:System.out.println("Addition:"+(n1 + n2));break;
		case 2:System.out.println("Subtraction:"+(n1 - n2));break;
		case 3:System.out.println("multiplication:"+(n1 * n2));break;
		case 4:System.out.println("division quocient:"+(n1 / n2));break;
		case 5:System.out.println("division reminder:"+(n1 % n2));break;
		default:System.out.println("Invalid operater/choice");System.exit(1);
			
		}
		System.out.println("hi");
	}
}

