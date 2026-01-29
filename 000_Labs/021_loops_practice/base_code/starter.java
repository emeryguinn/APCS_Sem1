/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		int x = 0;
		int num = (int) (Math.random()*1000);
		while(x < 1){
			System.out.println("Guess a number 1-1000");
			Scanner sc = new Scanner(System.in);
			int g = sc.nextInt();
			if(g == num){
				System.out.println("You guess correct!!!!!");
				x = x + 1;
			}
			else if(g > num){
				System.out.println("Sorry your number was too high try again");
			}
			else if(g < num){
				System.out.println("Sorry your number was too low try again");
			}
			
		}



		
	}
}
