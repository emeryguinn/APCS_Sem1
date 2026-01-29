/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.*;

class starter {
	public static void main(String args[]) {
		int[] arr = new int[20];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = (int)(Math.random() * 10) + 1; 
	}
		System.out.println("Array: ");
        for (int num : arr) {
            System.out.println(num + " ");
        }
        System.out.println("");
        int target = (int)(Math.random() * 10) + 1;
        System.out.println("Target number: " + target);

        int duplicateCount = 0;
        System.out.println("Duplicate indexes: ");

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                System.out.println(i + " ");
                duplicateCount++;
            }
        }
        System.out.println("Total duplicates of " + target + ": " + duplicateCount);
        System.out.println("Duplicates: ");
        boolean foundConsecutive = false;
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] == arr[i + 1]) {
                System.out.println("Consecutive number " + arr[i] +
                                   " found at indexes " + i + " and " + (i + 1));
                foundConsecutive = true;
            }
        }

        if (!foundConsecutive) {
            System.out.println("No consecutive duplicates found.");
        }
	}
      
}
