/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter a number");
		int num = sc.nextInt();
		int a = num + 1;
		int b = num + 2;
		int c = num + 3;
		int d = num + 4;
		int e = num + 5;
		System.out.println("Here are the next five numbers");
		System.out.println(num+", "+a+", "+b+", "+c+", "+d+", "+e);
		int aa = num * 2;
		int bb = num * 3;
		int cc = num * 4;
		int dd = num * 5;
		int ee = num * 6;
		System.out.println("Here are the next five multiples of: "+num);
		System.out.println(num+", "+aa+", "+bb+", "+cc+", "+dd+", "+ee);
		double z = 100/num;
		double x = 10/num;
		System.out.println("Here is your number divded by 100 and 10");
		System.out.println(z+" and "+x);
		


	}
}
