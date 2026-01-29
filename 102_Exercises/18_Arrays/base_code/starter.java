/*
 *	Author:
 *  Date:
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		int[] a = new int[1001]; 
		int c = 0;
		int i = 3;
		while(c < a.length){
			a[c] = i;
			i = i + 3;
			c++;
		}
		c = 0;
		while(c < a.length){
			System.out.println(a[c]);
			c++;
		}
		
		
		
		int[] aa = new int[1001];
		int cc = 0;
		int ii = 1000;
		while(cc < aa.length){
			a[cc] = i;
			ii--;
			cc++;
		}
		cc = 0;
		while(cc > a.length){
			System.out.println(a[cc]);
			cc++;
		}
	}
	
}
