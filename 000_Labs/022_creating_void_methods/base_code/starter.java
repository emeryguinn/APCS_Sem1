/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void toString(String x){
		
		System.out.println(x);
		return;
	}
	
	
	public static void toStringCombined(String z, String y){
		System.out.println(z+y);
		return;
	}
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		String x = "I am a potato";
		toString(x);
		System.out.println("Write a sentence:");
		String z = sc.nextLine();
		System.out.println("Write a sentence:");
		String y = sc.nextLine();
	
		
		toStringCombined(z,y);
	}
		
	 
		



		
	}

