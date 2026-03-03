package org.java_Basic;

public class Breakandcontinue1 
{
	public static void main(String[] args)
	{
		 for (int i = 1; i <= 15; i++) { // Loop beyond 10 to demonstrate both statements

	            // Use 'continue' to skip a specific number (e.g., skip 5 from being printed with the main print statement)
	            if (i == 5) {
	                System.out.println("Skipping: " + i);
	                continue; // Skips the rest of the loop body for this iteration
	            }

	            System.out.println(i);

	            // Use 'break' to stop the loop entirely when the target (10) is reached
	            if (i == 10) {
	                System.out.println("Target reached: " + i + ". Breaking the loop.");
	                break; // Terminates the loop immediately
	            }
	        }
	    }
	
	}

