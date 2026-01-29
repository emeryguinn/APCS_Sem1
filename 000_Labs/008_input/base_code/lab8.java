/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class lab8 {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.print("What is your name: ");
		String name = sc.nextLine();
		System.out.print("What is your age: ");
		int age = sc.nextInt();
		System.out.print("What month were you born: ");
		int month = sc.nextInt();
		System.out.print("What day were you born: ");
		int day = sc.nextInt();
		System.out.print("What year were you born: ");
		int year = sc.nextInt();
		System.out.print("If I have a dollar and two quarters, how much money do I have? (0.0-#): ");
		double money = sc.nextDouble();
		System.out.println("Your name is "+name+" your "+age+" years old and you were born on "+month+"/"+day+"/"+year+".");
		System.out.println("You have $"+money+" in you wallet");
	}
}
