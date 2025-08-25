package myproject;
import java.util.Scanner;

public class rectangle {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("enter l");
		int l = s.nextInt();
		System.out.println("enter b");
		int b = s.nextInt();
		int area = l * b;
		System.out.println(area);

	}

}
