/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter two numbers to create a range for your random numbers");
		System.out.println("Enter your first number:");
		int range = sc.nextInt();
		System.out.println("Enter your second number (make it bigger than your first): ");
		int rangee = sc.nextInt();
		int zz = rangee - range;
		int x = (int) (Math.random()* zz + range);
		int xx = (int) (Math.random()* zz + range);
		int xxx = (int) (Math.random()* zz + range);
		int xxxx = (int) (Math.random()* zz + range);
		int xxxxx = (int) (Math.random()* zz + range);
		System.out.println(x);
		System.out.println(xx);
		System.out.println(xxx);
		System.out.println(xxxx);
		System.out.println(xxxxx);
	}
}
