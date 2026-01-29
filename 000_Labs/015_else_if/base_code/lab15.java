/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class lab15 {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int num = (int) (Math.random() * 1001);
		
		System.out.println("Please enter a number 1 - 1000");
		int guess = sc.nextInt();
		if(guess == num){
			System.out.println("Your guess was correct.");
			System.out.println("The number was: "+num);
		}
		else if (guess > num){
			System.out.println("Your guess was wrong");
			System.out.println("The number is lower");
			System.out.println(num+ " is the number");
		} 
		else if (guess < num){
			System.out.println("Your guess was wrong");
			System.out.println("The number is higher");
			System.out.println(num+" is the number");
		} 
	}
}
