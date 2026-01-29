/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		Wizard [] wiz = new Wizard[101];
		Warrior [] war = new Warrior[101];
		for(int c = 0; c < 100; c++){
			wiz[c] = new Wizard();
			war[c] = new Warrior();
		}
		int wizd = 0;
		int ward = 0;
		while(wizd < 100 && ward < 100){
			wiz[wizd].attack(war[ward]);
			if(war[ward].isDead()){
				ward ++;
			}
			if(ward >= 100){
				break;
			}
			war[ward].attack(wiz[wizd]);
			if(wiz[wizd].isDead()){
				wizd ++;
			}
		}
		if(wizd < ward){
			int amount = 100 - wizd;
			System.out.println("The wizards won with "+amount+" left in their army");
		}
		else{
			int amount = 100 - ward;
			System.out.println("The Warriors won with "+amount+" let in their army");
		}
		
		
		
		
		
		
	
		
	
		

	}
}
