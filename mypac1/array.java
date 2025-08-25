package mypac1;

public class array {
	public static void main(String[] args) {
		int[] i = {10,40,59,3,1,0,6,48,10,54,36};
		int max = 0;
		for(int j=0;j<i.length;j++)
		{
			if(i[j] > max)
			{
				max = i[j];
			}
		}
		int min = max;
		for(int j=0;j<i.length;j++)
		{
			if(i[j] < min)
			{
				min = i[j];
			}
		}
		System.out.println("min:"+max);
		System.out.println("min:"+min);
	}
}
