package mypack2;

public class rotation {
    public static void rotate(int[] arr , int a)
    {
    	System.out.print("{");
		for(int i=a ; i < arr.length ; i++)
		{
			System.out.print(arr[i]+",");
		}
		for(int i=0 ; i< a ; i++)
		{
			if(i == a-1)
			{
				System.out.print(arr[i]);
				break;
			}
			System.out.print(arr[i]+",");
		}
        System.out.print("}");
    }
	public static void main(String[] args) {
		int[] arr = {1,2,3,4,5,6,7,8,9};
		int a = 2;
		rotate(arr,a);
		
	}

}
