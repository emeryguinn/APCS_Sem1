/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
        int size = (int)(Math.random() * (200 - 51 + 1)) + 51;  
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = (int)(Math.random() * 100) + 1;  
        }
         int min = Integer.MAX_VALUE; 
        int max = Integer.MIN_VALUE;
        double sum = 0;
        for (int value : arr) {
            if (value < min) min = value;
            if (value > max) max = value;
            sum += value;
        }
        double average = sum / size;
        System.out.println("Number of elements: " + size);
        System.out.println("Minimum value: " + min);
        System.out.println("Maximum value: " + max);
        System.out.println("Average value: " + average);
        System.out.print("Array values: ");
        for (int value : arr) {
            System.out.print(value + " ");
        }
        System.out.println();
    }



		
	
}
