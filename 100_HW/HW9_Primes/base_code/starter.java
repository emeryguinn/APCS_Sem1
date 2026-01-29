/*
 *	Author:
 *  Date:
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Input a number and we'll print out every prime until that number: ");
		int num = sc.nextInt();
		printNum(num);
		System.out.println(num);
		
		
	}
	public static boolean checkPrime(int n){
		if (n < 2) {
            return false;
        }
        
    	int d = 2;
    	while(d < n){
    		if(n % d == 0){
    			return false;
    		}
    		d++;
    	}
    	return true;
          
	
	}
	public static void printNum(int max){
		int cn = 2;
		while(cn < max){
			if(checkPrime(cn)){
				System.out.println(cn);
			}
			cn++;
		}
	}
}
