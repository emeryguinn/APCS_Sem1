/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class lab14 {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int num = (int) (Math.random() * 1001);
		System.out.println("Please enter a number 1 - 1000");
		int guess = sc.nextInt();
		boolean x = guess == num;
		if(x){
			System.out.println("Your guess was correct.");
			System.out.println("The number was: "+num);
		}
		else{
			System.out.println("Your guess was wrong");
			System.out.println("The number was: "+num);
		} 
	}
}
