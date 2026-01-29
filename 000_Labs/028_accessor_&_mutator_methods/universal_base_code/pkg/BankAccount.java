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
		if(isActive = true){
			bal = bal + b;
			return;
		}
		else{
			System.out.println("This account is not active");
		}
	}
	public void withdraw(double b){
		if(isActive = true){
			bal = bal - b;
			return;
		}
		else{
			System.out.println("This account is not active");
		}
	}
	
	public void displayAccountInfo(){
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
	public double getBalance(){
		System.out.println("Current acount balance: "+bal);
		return bal;
	}
	public String getOwner(){
		System.out.println("The owner of this account is"+owner);
		return owner;
	}
	public void setOwner(String oooo){
		owner = oooo;
		System.out.println("The owner of this account is"+owner);
		return;
	}
	public void closeAccount(){
		isActive = false;
		System.out.println("Account number:"+acountNum+" has been closed");
		return;
	}
	public void checkActive(){
		if(isActive = true){
			System.out.println("The account is active");
			return;
		}
		else{
			System.out.println("This account is not active");
			return;
		}
		
	}
	
	
}