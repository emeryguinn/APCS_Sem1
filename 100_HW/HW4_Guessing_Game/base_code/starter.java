/*e
 *	Author:
 *  Date:
 * 	Collaborator:
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int g = (int) (Math.random() * 3);
		
		if (g == 0){
			System.out.println("This is a guessing game I will give you two hints and you will get two guesses: ");
		    System.out.println("Hint 1: Its a planet in our solar system: ");
		    String guess1 = sc.nextLine();
		    if((guess1.equals("Saturn")) || guess1.equals("saturn")){
		    	System.out.println("You are correct!!!!!");
		    }
		    else{
		    	System.out.println("Wrong, Hint 2 It has a ring around it:");
			    String guess2 = sc.nextLine();
			    if((guess2.equals("Saturn")) || guess2.equals("saturn")){
			    	System.out.println("You are correct!!!!");
			    }
			    else{
				System.out.println("You are wrong it Saturn idiot");
			}
		}  
		
	    }
	    if (g == 1){
			System.out.println("This is a guessing game I will give you two hints and you will get two guesses: ");
		    System.out.println("Hint 1: Its an animal: ");
		    String guess1 = sc.nextLine();
		    if((guess1.equals("Dog")) || guess1.equals("dog")){
		    	System.out.println("You are correct!!!!!");
		    }
		    else{
		    	System.out.println("Wrong, Hint 2 It is furry and happy:");
			    String guess2 = sc.nextLine();
			    if((guess2.equals("Dog")) || guess2.equals("dog")){
			    	System.out.println("You are correct!!!!");
			    }
			    else{
				System.out.println("You are wrong its a dog");
			}
		}  
		
	    } 
	    
	    if (g == 2){
			System.out.println("This is a guessing game I will give you two hints and you will get two guesses: ");
		    System.out.println("Hint 1: Its a italian food ");
		    String guess1 = sc.nextLine();
		    if((guess1.equals("Pizza")) || guess1.equals("pizza")){
		    	System.out.println("You are correct!!!!!");
		    }
		    else{
		    	System.out.println("Wrong, Hint 2 It is very cheesy:");
			    String guess2 = sc.nextLine();
			    if((guess2.equals("Pizza")) || guess2.equals("pizza")){
			    	System.out.println("You are correct!!!!");
			    }
			    else{
				System.out.println("You are wrong it pizza");
			}
		}  
		
	    } 
	    
	    
		
	}
}
