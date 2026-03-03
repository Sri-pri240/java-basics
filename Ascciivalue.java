package org.java_Basic;

public class Ascciivalue 
{
	public static void main(String[] args) 
	{
		for (int i = 0; i <= 255; i++) {
            // Type-cast the integer value to a character
            char character = (char) i;
            
            // Print the character and its corresponding ASCII value
            System.out.println("The ASCII value of '" + character + "' = " + i);
        }
    }

	}
		
        

