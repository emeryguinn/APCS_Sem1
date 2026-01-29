/*
    Lecture note example - Input!!
*/
import java.util.Scanner;

class LectureInput{
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String item1 = "Burger";
        String item2 = "Fries";
        String item3 = "Salad";
        Double p1 = 5.50;
        Double p2 = 3.50;
        Double p3 = 4.50;
        System.out.println("Heres our menu");
        System.out.println("1. "+item1+" $"+p1);
        System.out.println("2. "+item2+" $"+p2);
        System.out.println("3. "+item3+" $"+p3);
        
        System.out.println("How many burgers would you like");
        int c1 = sc.nextInt();
        System.out.println("How many fries would you like");
        int c2 = sc.nextInt();
        System.out.println("How many salads do you want");
        int c3 = sc.nextInt();
        
        double p = c1 * p1;
        double o = c2 * p2;
        double i = c3 * p3;
        double total = i + o +p;
        System.out.println("Your total it $"+total);
        System.out.println("How much do you want to tip:");
        double t1 = 15;
        double t2 = 20;
        double t3 = 25;
        System.out.println("How much do you want to tip: 15% 20% 25%");
        double tip = sc.nextDouble();
        double gtotal = total / tip;
        double ggtotal = total + gtotal;
        System.out.println("Your grand total is: "+ggtotal);
        System.out.println("What is the name for yor order: ");
        String name = sc.nextLine();
        String namee = sc.nextLine();
        System.out.println("");
        
        System.out.println("Your Recipt: ");
        System.out.println(c1+" X Burger = $"+p);
        System.out.println(c2+" X Fries = $"+o);
        System.out.println(c3+" X Salad = $"+i);
        System.out.println("---------------------------");
        System.out.println("Total: "+ggtotal);
        System.out.println("Order name: "+namee);
        
	}
}
