package org.java_Basic;

public class Swapoftwonumber 
{
	public static void main (String [] args)
	{
		Integer a = 10;
        Integer b = 20;
        System.out.println("Before swapping, a = " + a + " and b = " + b);
        b = a + b - (a = b);
        
        System.out.println("Before swapping, a = " + a + " and b = " + b);
                           
       
	}
      
}
