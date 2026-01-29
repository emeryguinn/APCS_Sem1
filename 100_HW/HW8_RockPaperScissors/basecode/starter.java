/*
 *	Author:
 *  Date:
 *	Collaborator(s):
*/

import java.util.Scanner;

class starter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int loop = 0;
        while(loop < 1){
            System.out.println("Would you like to play the computer (yes/no/end): ");
            String start = sc.nextLine();
            if(start.equals("yes") || start.equals("Yes")){
                System.out.println("Please input what you want to do");
                System.out.println("1:rock");
                System.out.println("2:paper");
                System.out.println("3:scissors");
                String dec = sc.nextLine();
                String comp = computer();
                if(comp.equals(dec)){
                    System.out.println("You tied!!!!");
                }
                else if(comp.equals("rock") && dec.equals("paper")){
                    System.out.println("You won congrats!!!!!!");
                }
                else if(comp.equals("rock") && dec.equals("scissors")){
                    System.out.println("You lost :(");
                }
                else if(comp.equals("paper") && dec.equals("scissors")){
                    System.out.println("You won congrats!!!!!!");
                }
                else if(comp.equals("paper") && dec.equals("rock")){
                    System.out.println("Sorry you lost :(");
                }
                else if(comp.equals("scissors") && dec.equals("rock")){
                    System.out.println("Congrats you won!!!!!!");
                }
                else if(comp.equals("scissors") && dec.equals("paper")){
                    System.out.println("Sorry you lost :(");
                }
                    
                
            }
        }
        

    }
    public static String computer(){
        int x = (int) (Math.random() * 3);
        
        if(x==1){
            String xx = "rock";
            return xx;
        }
        else if(x==2){
            String yy = "paper";
            return yy;
        }
        else if(x==3){
            String zz = "scissors";
            return zz;
        }
        return "idk";
    }
    
}
