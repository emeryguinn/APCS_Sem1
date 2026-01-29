/*
	Author:
	Date:
*/
import java.util.*;
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		System.out.println("What do you want");
		Scanner sc = new Scanner(System.in);
		String sen = sc.nextLine();
		int x = 0;
		int y = 1;
		String fullsen = "";
		String letter = "";
		for(int i = 0; i < sen.length(); i++){
			if(i % 2 == 0){
				letter = (sen.substring(x,y)).toLowerCase();	
			}
			else{
				letter = (sen.substring(x,y)).toUpperCase();
			}
			x++;
			y++;
			fullsen = fullsen + letter;
		}
		System.out.println(fullsen);

		

	}
}
