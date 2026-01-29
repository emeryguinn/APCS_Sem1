/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;

class starter {
	public static String randName(){
		int rand = (int)(Math.random()*7);
		switch(rand){
			case 0: return "Dopey"; 
			case 1: return "Bashful";
			case 2: return "Grumpy";
			case 3: return "Sleepy";
			case 4: return "Sneezy";
			case 5: return "Happy";
			case 6: return "Doc";
            default: return "Happy";
		}
	}

	public static void main(String args[]) {
		// Your code goes below here
		PooleDwarf a = new PooleDwarf(randName(), 14);
		PooleDwarf b = new PooleDwarf(randName(), 9);
		PooleDwarf c = new PooleDwarf(randName(), 11);
		PooleDwarf d = new PooleDwarf(randName(), 19);
		PooleDwarf e = new PooleDwarf(randName(),27);
		PooleDwarf f = new PooleDwarf(randName(), 2);
		PooleDwarf g = new PooleDwarf(randName(), 34);
		int cc = 0;
		if(a.getName() == b.getName()){
			cc++;
		}
		if(a.getName() == c.getName()){
			cc++;
		}
		if(a.getName() == d.getName()){
			cc++;
		}
		if(a.getName() == e.getName()){
			cc++;
		}
		if(a.getName() == f.getName()){
			cc++;
		}
		if(a.getName() == g.getName()){
			cc++;
		}
		
		System.out.println("There were "+cc+" duplicates of "+a.getName());
		
	}
}
