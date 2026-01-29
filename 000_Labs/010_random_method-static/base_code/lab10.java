/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class lab10 {
	public static void main(String args[]) {
			Scanner sc = new Scanner(System.in);
			int x = (int) (Math.random() * 10);
			System.out.println("A number between 0 - 9: "+x);
			
			int z = (int) (Math.random() * 101);
			System.out.println("A number between 1 - 100: "+z);
			
			double w = (double)(Math.random() + 2.5);  
			System.out.println("A number between 2.5 - 3.5: "+w);
			 
			double n = (double)(Math.random() * 589 + 14);
			System.out.println("A number between 14 - 589: "+n);
			 
	}
}
