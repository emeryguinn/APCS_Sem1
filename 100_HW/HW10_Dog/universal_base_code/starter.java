/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Dog a = new Dog("Maddyo", 16);
		Dog b = new Dog("emerson", 61);
		
		boolean x = a.isSleeping();
		if(x){
			System.out.println("The dog is sleeping");
		}
		else{
			a.bark();
		}
		boolean y = b.isSleeping();
		if(y && !x){
			b.bark();
		}
		else if(!y && !x){
			b.bark();
		}
		else{
			System.out.println("The dog does nothing");
		}
		



	}
}
