package mypac1;

public class arraysort {
	public static void main(String[] args) {
		int a[] = {3,3,3,6,6,6,8,8,8,1,1,1,1,3,3,3,6,6};
		int l = a.length;
		int temp;
		for(int i=0 ; i < l-1 ; i++)
		{
		    for(int j=0 ;j < l-1-i ; j++)
		    {
		    	if(a[j] > a[j+1])
		    	{
		    	    temp = a[j];
		    	    a[j] = a[j+1];
		    	    a[j+1] = temp;
		    	}
		    }
		}
		int c=0;
		System.out.println(a[0]);
        for(int j=0;j<l-1;j++)
        {
        	if(a[j]==a[j+1])
        	{
        		c+=1;
        	}
        	if(c<1)
        	{
        		System.out.println(a[j+1]);
        	}
        	c=0;
        }
	}
}
