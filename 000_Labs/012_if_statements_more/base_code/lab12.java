/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class lab12 {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter a number: ");
		int a = sc.nextInt();
		System.out.println("Please enter another number: ");
		int b = sc.nextInt();
		boolean x = a != b;
		if(x)
		{
			System.out.println("Your numbers are different");
		}
		else
		{
			System.out.println("Your numbers are the same");
		}
		
	}
}
