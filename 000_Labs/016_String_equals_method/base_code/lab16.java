/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class lab16 {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Would you like to be a Warrior, Wizard, or Rouge");
		String role = sc.nextLine();
		if((role.equals("Warrior")) || role.equals("warrior")) {
			System.out.println("You have chosen Warrior.");
		}
		else if((role.equals("Wizard")) || role.equals("wizard")) {
			System.out.println("You have chosen Wizard hazzaa");
		}
		else if((role.equals("Rouge")) || role.equals("rouge")) {
			System.out.println("You have chosen Rouge!!!!!");
		}
	}
}
