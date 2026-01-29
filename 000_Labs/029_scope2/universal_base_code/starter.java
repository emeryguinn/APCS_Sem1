/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Donkey d = new Donkey();
		Ogre shrek = new Ogre();
		if(shrek.isUgly()){
			String statement = new String(shrek + " IS UGLY!");
			System.out.println(statement);
		}
		
		d.interact(shrek);
		int i = 0;
		while(i < 5){
			i++;
			shrek.interact(d);
		}
		System.out.println("That printed out " + i + " times");

	}
}
