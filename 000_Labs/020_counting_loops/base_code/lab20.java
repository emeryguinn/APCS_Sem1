/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class lab20 {
	public static void main(String args[]) {
		System.out.println("What is your name: ");
		int x = 1;
		Scanner sc = new Scanner(System.in);
		String name = sc.nextLine();
		while (x < 6){
			System.out.println(x+"."+name);
			x = x + 1;
		}



		
	}
}
