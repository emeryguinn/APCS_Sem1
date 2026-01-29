/*
 *	Author:
 *  Date:
 * 	Collaborator(s):
*/
import pkg.*;
import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Employee michael = new Employee();
		michael.employeeToString();
		Employee Dwight = new Employee(1987, "Dwight", "Schrute", 4416.66);
		Dwight.employeeToString();
		Employee jim = new Employee(2474, "Jim", "Halpert", 4416.66);
		jim.employeeToString();
		Employee pam = new Employee(2011, "Pam", "Beesly", 2250);
		pam.employeeToString();
		Employee mec = new Employee(4299, "Mec", "cer", 9999.99);
		mec.employeeToString();
		
		mec.raiseSalary(101);
		System.out.println("Congratulations mec you have done the best you will get a 100 percent raise, here is your new salary: "+mec.getSalary()+" here is your new annual salary: "+mec.getAnnualSalary());
		pam.cutSalary(1000);
		System.out.println("Pam ur a bum and did nothing so you get ur salary cut heres your new salary: "+pam.getSalary()+" here is your new annual salary: "+pam.getAnnualSalary());
		jim.raiseSalary(50);
		System.out.println("Jim u did ur work and ur cool so heres ur new salary: "+jim.getSalary()+" here is your new annual salary: "+jim.getAnnualSalary());
		Dwight.raiseSalary(25);
		System.out.println("Dwight You did average so u get a raise heres ur salary: "+Dwight.getSalary()+" here is your new annual salary: "+Dwight.getAnnualSalary());
		
		
	}
}
