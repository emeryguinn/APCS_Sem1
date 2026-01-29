/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter the # of rows: ");
		int row = sc.nextInt();
		System.out.println("Please enter the # of columns: ");
		int col = sc.nextInt();
		int [][] arr = new int [row] [col];
		for(int i = 0; i < arr.length; i++){
			for(int ii = 0; ii < arr[0].length; ii++){
				arr[i][ii] = (int)(Math.random() * 10);

			}
		}
		for(int i  = 0; i < arr.length; i++){
			for(int ii = 0; ii < arr[0].length; ii++){
				System.out.print(arr[i][ii]);
			}
			System.out.println();
		}
		System.out.println("Here is the average of all the Numbers: ");
		System.out.println("Here is the averrage of all of the numbers:");
		System.out.println(averageOfAll(arr));
		average(arr);
		
		
	}
	public static void average(int[][] arr){
		
		
		for(int i = 0; i < arr.length; i++){
			int sum = 0;
			int avg = 0;
			for(int ii = 0; ii < arr[0].length; ii++){
				avg += arr[i][ii];
			}
			sum = avg/arr[i].length;
			System.out.println("The average of row: "+i+" is "+sum);
		}
	}
	
	public static int averageOfAll(int[][] arr){
		int avg = 0;
		int c = 0;
		for(int i = 0; i < arr.length; i++){
			for(int ii = 0; ii < arr[0].length; ii++){
				avg += arr[i][ii];
				c++;
			}
		}
		return avg / c;
	}
	
	
}

