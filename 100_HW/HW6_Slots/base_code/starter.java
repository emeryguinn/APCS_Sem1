/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Slot Machine Rules: ");
        System.out.println("1. Each player starts with $100");
        System.out.println("2. Input a wager less than or equal to your total money");
        System.out.println("3. The slot machine will roll 3 numbers:");
        System.out.println("   a. If two numbers match you double your wager");
        System.out.println("   b. If three numbers match you triple your wager");
        System.out.println("   c. If none match you lose your wager");
        System.out.println("_____________________________________________________");

        System.out.println("Do you want to play: yes or Yes");
        String decision = sc.nextLine();

        if ((decision.equals("Yes")) || (decision.equals("yes"))) {
            int money = 100;  
            boolean playing = true;

            while (playing && money > 0) {
                System.out.print("You have $" + money + ". How much do you want to wager: ");
                int p = sc.nextInt();

                
                while (p > money || p <= 0) {
                    System.out.println("Invalid wager. You only have $" + money + ". Try again:");
                    p = sc.nextInt();
                }

                
                int x = (int) (Math.random() * 50);
                int y = (int) (Math.random() * 50);
                int z = (int) (Math.random() * 50);
                System.out.println(x + " | " + y + " | " + z);

                
                if (x == y && y == z) {
                    System.out.println("Jackpot! You won triple your wager!");
                    money += p * 2; 
                } else if (x == y || x == z || y == z) {
                    System.out.println("Congrats, two match! You won double your wager!");
                    money += p;  
                } else {
                    System.out.println("Sorry, no match. You lost your wager.");
                    money -= p;
                }

                
                if (money <= 0) {
                    System.out.println("You're out of money! Game over.");
                    break;
                }

                System.out.println("You now have $" + money + ".");
                System.out.println("Do you want to keep playing? (yes/no)");
                sc.nextLine(); 
                String pl = sc.nextLine();
                if (pl.equalsIgnoreCase("no")) {
                    playing = false;
                }
            }
            System.out.println("You leave the game with $" + money + ". See you soon!");
        }
        
    }
}