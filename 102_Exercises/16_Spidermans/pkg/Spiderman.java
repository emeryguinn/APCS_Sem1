package pkg;
import java.util.Scanner;
import java.util.Random;


public class Spiderman {
	String actor;		
	int age;			
	String villain;		

	
public Spiderman(){
	actor = "unknown";
	age = 0;
	villain = "unknown";
}	
public Spiderman(String ac){
	actor = ac;
	age = 0;
	villain = "unknown";
}
public Spiderman(int ag){
	actor = "unknown";
	age = ag;
	villain = "unknown";
}
public Spiderman(String ac, int ag){
	actor = ac;
	age = ag;
	villain = "unknown";
	
}
public Spiderman(String ac, int ag, String vil){
	actor = ac;
	age = ag;
	villain = vil;
}








	
public void getInfo(){
	System.out.println("--------- Spiderman info ---------");
	System.out.println("Actor name: "+actor);
	System.out.println("Actor age: "+age);
	System.out.println("Villain name: "+villain);
	System.out.println("----------------------------------");
	
}
public void ageLater(int years){
	int yy = age + years;
	System.out.println("In "+years+" years "+actor+" will be "+yy);
	return;
}

public void getAge(){
	System.out.println(actor+" is "+age+" years old");
	return;
}
public void getVillian(){
	System.out.println(actor+"'s villain is "+villain);
	return;
}
public void changeAge(int aaggee){
	age = aaggee;
	return;
}
public void changeName(String name){
	actor = name;
	return;
}




	// ---------------------------------------
	public void fight(){
		System.out.println("Spidey shoots his web at " + villain);
	}

	public void printArt(){				// Prints out Spidey!
	System.out.println("           :              ");  
    System.out.println("           ;              ");   
    System.out.println("          :               ");   
    System.out.println("          ;               ");   
    System.out.println("         /                ");   
    System.out.println("       o/                 ");   
    System.out.println("     ._/\\___,             ");    
    System.out.println("         \\                ");   
    System.out.println("         /    			  "); 
	}
}
