package myproject;

public class inheritence1 {
	private int pid;
	private String name;
	private int price;
    void Product()
    {
    	System.out.println(" >> Product object constructed");
    }
    void setprojectdetails(int pid,String name,int price)
    {
    	this.pid = pid;
    	this.name = name;
    	this.price = price;
    	System.out.println(">> Data");
    }
    void showproductdetails()
    {
    	System.out.println("---Product ID: "+ pid + "---");
    	System.out.println("Name:\t"+name);
    	System.out.println("price:\t"+price);
    	System.out.println("-----------------------------");
    }
    
	public static void main(String[] args) {
		inheritence1 product = new inheritence1();
		System.out.println("product is:"+product);//5ca881b5
		
		//writing data
		product.setprojectdetails(100,"apple",50);
		
		//reading
		product.showproductdetails();
		
		//writing data directly
		inheritence1 product1 = new inheritence1();
		product1.pid = 101;
		product1.name = "ipad";
		product1.price = 100;
		product1.showproductdetails();
		
		
	}

}
