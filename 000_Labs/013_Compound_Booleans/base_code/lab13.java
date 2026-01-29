/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class lab13 {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter your first number:");
		int a = sc.nextInt();
		System.out.println("Please enter your secound number: ");
		int b = sc.nextInt();
		System.out.println("Please enter your third number");
		int c = sc.nextInt();
		if((a > b) && (a > c)){
			System.out.println(a+" is the biggest number");
		}  
		if((a<b) && (a<c)){
			System.out.println(a+" is the smallest number");
		}
		if((b>a) && (b>c)){
			System.out.println(b+" is the biggest number");
		}
		if((b<a) && (b<c)){
			System.out.println(b+" is the samllest number");
		}
		if((c>a) && (c>b)){
			System.out.println(c+" is the biggest number");
		}
		if((c<a) && (c<b)){
			System.out.println(c+" is the smallest number");
		}
	}
}
