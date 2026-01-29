/*
 *	Author:  
 *  Date: 9
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		System.out.println("Enter a first name and last name with a space in the middle:");
		Scanner sc = new Scanner(System.in);
		String name = sc.nextLine();
		int space = name.lastIndexOf(" ");
		String lastName = name.substring(space + 1);
		System.out.println("Last name: "+lastName);


		
	}
}
