/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;
import java.util.Scanner;
class starter {
	public static void main(String args[]) {
		BankAccount x = new BankAccount();
		BankAccount a = new BankAccount("Emery Guinn", 9999.99);
		BankAccount b = new BankAccount("Mateo Verweyen", 52.92);
		BankAccount c = new BankAccount("Mathew Chang", 6.7);
		BankAccount d = new BankAccount("Mr.pool", 397.93);
		System.out.println("Welcome to the Emery ATM:");
		System.out.println("---------------------------");
		System.out.println("What you you like to do ");
		Scanner sc = new Scanner(System.in);
		System.out.println("1. Nothing");
		System.out.println("2. Owner ");
		System.out.println("3. Owner and balance");
		System.out.println("---------------------------");
		int dec = sc.nextInt();
		
		if(dec == 2){
			System.out.println("What is the name of your account");
			System.out.println("----------------------------------");
			String nqewrsaf = sc.nextLine();
			String name = sc.nextLine();
			BankAccount aa = new BankAccount(name);
			System.out.println("-- Acount info --");
			aa.acountDetails();
			System.out.println("Would you like to check the balance of your account: yes/no");
			String de = sc.nextLine();
			if (de.equals("yes") || de.equals("Yes")){
				aa.balance();
			}
			else{
				
			}
			System.out.println("Thanks for coming to the Emery ATM");
		}
		else if(dec == 3){
			System.out.println("What is the name of your account");
			System.out.println("----------------------------------");
			String nqewrsaf = sc.nextLine();
			String name = sc.nextLine();
			System.out.println("What are you initaly depositing into this account");
			System.out.println("----------------------------------");
			Double bally = sc.nextDouble();
			BankAccount bb = new BankAccount(name,bally);
			System.out.println("-- Acount info --");
			bb.acountDetails();
			System.out.println("Would you like to check the balance of your account: yes/no");
			String desopfja = sc.nextLine();
			String de = sc.nextLine();
			if (de.equals("yes") || de.equals("Yes")){
				bb.balance();
			}
			else{
				
			}
			System.out.println("Thanks for coming to the Emery ATM");
			
		}
		else if(dec == 1){
			BankAccount cc = new BankAccount();
			System.out.println("-- Acount Details --");
			cc.acountDetails();
			System.out.println("Would you like to check the balance of your account: yes/no");
			String desopfja = sc.nextLine();
			String de = sc.nextLine();
			if (de.equals("yes") || de.equals("Yes")){
				cc.balance();
			}
			else{
				
			}
			System.out.println("Thanks for coming to the Emery ATM");
			
			
			
			
		}
		

		
	}
}
