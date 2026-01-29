/*
 *	Author:  
 *  Date: 
*/

package pkg;
import java.util.*;


public class BankAccount {
	// -------GLOBAL VARIABLES-------
	String owner;
	int acountNum;
	double bal;
	boolean isActive;
	private static int NextAcountNum = (int) (Math.random()+ 50 * 950);

	// -------CONSTRUCTORS-------
	public BankAccount(){
		owner = "unknown";
		acountNum = NextAcountNum;
		NextAcountNum ++;
		bal = 0;
		isActive = true;
	}
	public BankAccount(String ow){
		owner = ow;
		acountNum = NextAcountNum;
		NextAcountNum ++;
		bal = 0;
		isActive = true;
	}
	public BankAccount(String ow, double ba){
		owner = ow;
		acountNum = NextAcountNum;
		bal = ba;
		isActive = true;
	}

	// -------METHODS-------
	public void deposit(double b){
		bal = b;
		return;
	}
	
	public void acountDetails(){
		System.out.println("----------------------");
		System.out.println("Owner: "+owner);
		System.out.println("Acount number: "+acountNum);
		System.out.println("Balance: "+bal);
		if(isActive){
			System.out.println("Status: Active");
		}
		else{
			System.out.println("Status: Not Active");
		}
	}
	public double balance(){
		System.out.println("Current acount balance: "+bal);
		return bal;
	}
}