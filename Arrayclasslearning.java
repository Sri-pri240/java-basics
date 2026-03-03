package org.java_Basic;

public class Arrayclasslearning 
{
	public static void main(String[] args)
	{
		int ar[] = {10,20,30,45,58,68,2,3,4,54};
		
		int min =ar[0];
		
		
		for(int i : ar)
		{
			if(i<min)
			{
				min=i;
			}
		}
		
		System.out.println("Minimum value of array is " + min);
	}

}
