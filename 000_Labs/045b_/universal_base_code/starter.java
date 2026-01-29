/*
 *	Author:  
 *  Date: 
*/

import java.util.*;
import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		/*
			Create a program that creates a crossword puzzle hiding 1 word given by the user!

			1. Take a word from the user
			2. Create a 2D String array with a size of 5 larger than the word size in both directions
			3. Choose what direction the word should hide in
				- Vertical, Horizontal, Diagonal
				- EXTRA: Choose if the word should hide forward or backwards
			4. For each letter in the word, hide it into a spot in the 2D array
				- This spot should be chosen randomly within the bounds of the 2D array
			5. Once the word is stored in the array, fill up the rest of the array
				- Note what value is stored in the String array and replacing non-filled values with random letters
				- Given the letters array, choose a random letter to populate it with
			6. Print out the crossword puzzle!
			7. Ask a friend to find the word!
		*/
			String[] letters = {
	            "a","b","c","d","e","f","g","h","i","j",
	            "k","l","m","n","o","p","q","r","s","t",
	            "u","v","w","x","y","z"
	        };
			Scanner sc = new Scanner(System.in);
			System.out.println("Please input a word for the crossword puzzle: ");
			String word = sc.nextLine();
			String[][] puzzle = new String [word.length() + 5][word.length() + 5];
			int direction = (int) (Math.random() * 3);
			int row = 0;
			int col = 0;
			if(direction == 0){
				row = (int) (Math.random() * (word.length() + 5));
				col = (int) (Math.random() * word.length());
			}
			if(direction == 1){
				row = (int) (Math.random() * word.length());
				col = (int) (Math.random() * (word.length() + 5));
			}
			if(direction == 2){
				row = (int) (Math.random() * word.length());
				col = (int) (Math.random() * word.length());
			}
			
			for(int i = 0; i < word.length(); i++){
				if(direction == 0){
					puzzle[row][col + i] = word.substring(i,i+1);
				}
				else if(direction == 1){
					puzzle[row + i][col] = word.substring(i,i+1);
				}
				else{
					puzzle[row + i][col + i] = word.substring(i,i+1);
				}
			}
			
			int a = 0;
			for(int r = 0; r < word.length() + 5; r++){
				for(int c = 0; c < word.length() + 5; c++){
					if(puzzle[r][c] == null){
						a = (int)(Math.random() * letters.length);
						puzzle[r][c] = letters[a];
					}
				}
			}
			
			for(int r = 0; r < puzzle.length; r++){
				for(int c = 0; c <puzzle[0].length; c++){
					System.out.print(puzzle[r][c] + " ");
				}
				System.out.println();
			}
			
			
	
			
	
			
		}
	}
