/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class lab17 {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("What is your name");
		String name = sc.nextLine();
		System.out.println("What is your title ex: Glendale Gooner");
		String title = sc.nextLine();
		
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
		
		int sp = 20;
		System.out.println("You have 20 skill points to spend in the following: Strength, Dexterity, Intelligence, and Charisma. Spend them wisely.");
		System.out.print("Strength(1-10): ");
		int str = sc.nextInt();
		
		if((str < sp) && (str <= 10)){
			sp = sp - str;
		}
		else{
			System.out.println("You don't have enough points or you used more than 10 please restart.");
			System.exit(0);
		}
		
		
		
		System.out.print("Dexterity(1-10): ");
		int dex = sc.nextInt();
		
		if((dex < sp) && (dex <= 10)){
			sp = sp - dex;
		}
		else{
			System.out.println("You don't have enough points or you used more than 10 please restart.");
			System.exit(0);
		}
		
		
		
		System.out.print("Intelligence(1-10): ");
		int tel = sc.nextInt();
		if((tel < sp) && (tel <= 10)){
			sp = sp - tel;
		}
		else{
			System.out.println("You don't have enough points or you used more than 10 please restart.");
			System.exit(0);
		}
		
		
		System.out.print("Charisma(1-10): ");
		int cha = sc.nextInt();
		if((cha < sp) && (cha <= 10)){
			sp = sp - cha;
		}
		else{
			System.out.println("You don't have enough points or you used more than 10 please restart.");
			System.exit(0);
		}
		
		System.out.println("");
		System.out.println("");
		System.out.println("");
		System.out.println("You are "+name+" the "+title+" of CVHS");
		System.out.println("Strength - "+str);
		System.out.println("Dexterity - "+dex);
		System.out.println("Intelligence - "+tel);
		System.out.println("Charisma - "+cha);
	}
}
