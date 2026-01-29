/*
	Author: 
	Date: 
	Collaborator(s):
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		Spiderman a = new Spiderman("Tobey Maguire", 48, "Green Goblin");
		Spiderman b = new Spiderman("Andrew Garfield", 40, "Electro");
		Spiderman c = new Spiderman("Tom Holland", 27, "The Vulture");
		Spiderman d = new Spiderman("Emery goon", 61, "Mateo bumweyen");
		d.getInfo();
		a.getInfo();
		b.getInfo();
		c.getInfo();
		
		d.ageLater(6);
		d.printArt();

		
	}
}
