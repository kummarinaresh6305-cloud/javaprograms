package mypack2;
import java.util.*;
class Video
{
	Scanner sc = new Scanner(System.in);
	String VideoName;
	boolean Checkout;
	int rating;
	void getName()
	{
		System.out.println("Enter the name of the video you want to add:");
		VideoName = sc.nextLine();
		System.out.println("Video " + VideoName + " added successfully");
	}
	void doCheckout()
	{
		System.out.println("Enter the name of the video you want to check out:");
  	    String s = sc.nextLine();
  	    System.out.println("Video " + VideoName + " checked out successfully");
	}
	void doReturn()
	{
		System.out.println("Enter the name of the video you want to Return:");
  	    String s = sc.nextLine();
		System.out.println("Video " + VideoName + " returned successfully");
	}
	void receiveRating()
	{
		System.out.println("Enter the name of the video you want to Rate:");
  	    String s = sc.nextLine();
  	    System.out.println("Enter the Rating for this video:");
  	    int r = sc.nextInt();
		rating = r; 
		System.out.println("Rating "+ r + " has been mapped to the video "+ s);
	}
	void getCheckout(boolean x)
	{
		Checkout = x; 
	}

	void display()
	{
		System.out.println(VideoName +"  "+ Checkout +" "+ rating);
		
	}
}
public class VideoLaucher {
	public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         int ch;
        Video v = new Video();
         do
         {
        	 System.out.println("MAIN MENU");
        	 System.out.println("=========");
        	 System.out.println("1. Add Videos:");
        	 System.out.println("2. Check Out Videos:");
        	 System.out.println("3. Return Videos:");
        	 System.out.println("4. Recrive Rating Videos:");
        	 System.out.println("5. List Inventory:");
        	 System.out.println("6. Exit:");
        	 System.out.println("Enter your choice:");
        	 ch = sc.nextInt(); 
        	 switch(ch)
        	 {
        	      case 1: 
        	      {
        	    	  v.getName();
        		      break;
               	  }
        	      case 2:
        	      {
        	    	  v.doCheckout();
        	    	  v.getCheckout(true);
        	    	  break;
        	      }
        	      case 3:
        	      {
        	    	  v.doReturn();
        	    	  v.getCheckout(false);
        	    	  break;
        	      }
        	      case 4:
        	      {
        	    	  
        	    	  v.receiveRating();
        	    	  break;
        	      }
        	      case 5:
        	      {
        	    	  v.display();
        	    	  break;
        	      }
        	      case 6:
        	      {
        	    	  System.out.println("Exiting...!! Thanks for using the application.");
        	    	  break;
        	      }
        	      default:
        	    	  System.out.println("Invalid choice");
        	 }
        	 
         }while(ch != 6);
	}
}
