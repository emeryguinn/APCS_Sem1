/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class lab23 {
	public static int pow(int x ,int y){
		
		int b = 1;
		int a = 0;
		while(a < y){ 
			b = b * x;
			a++;
		}
		return b;
	}
	
	
	
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.print("What is your first number: ");
		int x = sc.nextInt();
		System.out.print("What is your exponent number: ");
		int y = sc.nextInt();
		System.out.print(pow(x,y));
	
		
		



		
	}
}
