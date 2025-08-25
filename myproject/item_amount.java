package myproject;
import java.util.Scanner;
public class item_amount {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("enter item number");
		int item_num = s.nextInt();
		System.out.println("enter item name");
		String item_name = s.next();
		System.out.println("enter item rate");
		int item_rate = s.nextInt();
		System.out.println("enter item quantity");
		int item_qua = s.nextInt();
		int amount = item_rate * item_qua;
		int discount = 0;
		if(amount > 1000 && amount < 2000)
			discount += 0.1 * amount;
		if(amount >= 2000 && amount < 3000)
			discount += 0.15 * amount;
		if(amount >= 3000 && amount < 5000)
			discount += 0.2 * amount;
		if(amount > 5000)
			discount += 0.25 * amount;
		int net_amount = amount - discount;
		System.out.println("item number:"+item_num);
		System.out.println("item name  :"+item_name);
		System.out.println("amount     :"+amount);
		System.out.println("discount   :"+discount);
		System.out.println("net amount :"+net_amount);
		
		

	}

}
