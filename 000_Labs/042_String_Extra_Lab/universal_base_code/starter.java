/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		System.out.println("Please enter a sentence: ");
		Scanner sc = new Scanner(System.in);
		String sen = sc.nextLine();
		String ans = "";
		while(sen.indexOf(" ") != -1){
			int space = sen.indexOf(" ");
			String word = sen.substring(0, space);
			sen = sen.substring(space + 1);
			ans = word + " " + ans;
		}
		ans = sen + " " + ans;
		System.out.println(ans);
	}
}
