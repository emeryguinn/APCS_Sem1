/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("What picture would you like, A house, A computer,A fish");
		String pic = sc.nextLine();
		if (pic.equals("House")){
			System.out.println("__________");
			System.out.println("|         |");
			System.out.println("|   __    |___________ ");
			System.out.println("|  |  |               |");
			System.out.println("|  |__|        __     |");
			System.out.println("|             |  |    |");
			System.out.println("|_____________|__|____|");
		}
		else if (pic.equals("Computer")){
			System.out.println("_____________________");
			System.out.println("|-------------------|");
			System.out.println("|  system.out.print |");
			System.out.println("|  int x= 10;       |");
			System.out.println("|  if(boolean)      |");
			System.out.println("|                   |");
			System.out.println("|-------------------|");
			System.out.println("|___________________|");
			System.out.println("       _|  |_");
			System.out.println("      |______| ");
			
		}
		else if (pic.equals("Face")){
			System.out.println("     |     |");
			System.out.println("     |     |  ");
			System.out.println("               ");
			System.out.println("    |________|");
			
		}
		else{
			System.out.println("That is not an option idiot restart");
		}
	}
}
