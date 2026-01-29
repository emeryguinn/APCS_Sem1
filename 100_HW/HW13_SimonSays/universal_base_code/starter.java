/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.Scanner;
import pkg.Colors;

class starter {
    public static void main(String args[]) {

        Scanner kb = new Scanner(System.in);

        int diff = 0;
        boolean valid = false;
        while (!valid) {
            System.out.println("Choose a difficulty:");
            System.out.println("1. Easy");
            System.out.println("2. Medium");
            System.out.println("3. Hard");
            System.out.print("Enter your choice: ");

            if (kb.hasNextInt()) {
                diff = kb.nextInt();
                valid = true;
            } else {
                System.out.println("Invalid input! Enter a number.\n");
                kb.nextLine();
            }
        }

        kb.nextLine();

        String[] colorWords = {"Red", "Blue", "Green", "Yellow", "Purple"};

        if (diff == 1) {
            System.out.println("\n=== Difficulty 1 ===");
            int round = 1;

            outer1:
            while (true) {
                String[] sequence = new String[round];
                for (int i = 0; i < round; i++) {
                    sequence[i] = getColorWord(colorWords);
                }

                System.out.println("Memorize this sequence:");
                printArray(sequence);

                System.out.println("Memorize the phrase — starting countdown (5 seconds)...");
                delay(5);
                clearScreen();

                String[] inputWords = new String[round];
                for (int i = 0; i < round; i++) {
                    System.out.print("Enter color #" + (i + 1) + ": ");
                    inputWords[i] = kb.nextLine().trim();
                }

                boolean correct = true;
                for (int i = 0; i < round; i++) {
                    if (!inputWords[i].equalsIgnoreCase(sequence[i])) correct = false;
                }

                if (!correct) {
                    System.out.println("You lost! The correct sequence was:");
                    printArray(sequence);
                    break outer1;
                } else {
                    System.out.println("Correct! Next round.\n");
                    round++;
                }
            }
        }

        else if (diff == 2) {
            System.out.println("\n=== Difficulty 2 ===");
            int round = 1;

            outer2:
            while (true) {
                String[] sequence = new String[round];
                String[] textColors = new String[round];
                int[] checkType = new int[round]; 

                for (int i = 0; i < round; i++) {
                    sequence[i] = getColorWord(colorWords);
                    textColors[i] = getColorWord(colorWords);
                    checkType[i] = Math.random() < 0.5 ? 1 : 2;
                }

                System.out.println("Memorize this sequence:");
                for (int i = 0; i < round; i++) {
                    Colors.println(sequence[i], "BRIGHT_" + textColors[i]);
                }

                System.out.println("Memorize the phrase — starting countdown (5 seconds)...");
                delay(5);
                clearScreen();

                String[] inputWords = new String[round];
                for (int i = 0; i < round; i++) {
                    if (checkType[i] == 1) System.out.print("Enter WORD #" + (i + 1) + ": ");
                    else System.out.print("Enter TEXT COLOR #" + (i + 1) + ": ");

                    inputWords[i] = kb.nextLine().trim();
                }

                boolean correct = true;
                for (int i = 0; i < round; i++) {
                    if ((checkType[i] == 1 && !inputWords[i].equalsIgnoreCase(sequence[i])) ||
                        (checkType[i] == 2 && !inputWords[i].equalsIgnoreCase(textColors[i]))) {
                        correct = false;
                    }
                }

                if (!correct) {
                    System.out.println("You lost! Correct sequence:");
                    for (int i = 0; i < round; i++) {
                        Colors.print(sequence[i], "BRIGHT_" + textColors[i]);
                        System.out.print(" [" + textColors[i] + "]\n");
                    }
                    break outer2;
                } else {
                    System.out.println("Correct! Next round.\n");
                    round++;
                }
            }
        }

        else if (diff == 3) {
            System.out.println("\n=== Difficulty 3 ===");
            int round = 1;

            outer3:
            while (true) {
                String[] sequence = new String[round];
                String[] textColors = new String[round];
                String[] bgColors = new String[round];
                int[] checkType = new int[round]; 

                for (int i = 0; i < round; i++) {
                    sequence[i] = getColorWord(colorWords);
                    textColors[i] = getColorWord(colorWords);
                    bgColors[i] = getColorWord(colorWords);

                    double r = Math.random();
                    if (r < 1.0/3) checkType[i] = 1;
                    else if (r < 2.0/3) checkType[i] = 2;
                    else checkType[i] = 3;
                }

                System.out.println("Memorize this sequence:");
                for (int i = 0; i < round; i++) {
                    Colors.println(sequence[i], "BRIGHT_" + textColors[i], "BG_" + bgColors[i]);
                }

                System.out.println("Memorize the phrase — starting countdown (5 seconds)...");
                delay(5);
                clearScreen();

                String[] inputWords = new String[round];
                for (int i = 0; i < round; i++) {
                    if (checkType[i] == 1) System.out.print("Enter WORD #" + (i + 1) + ": ");
                    else if (checkType[i] == 2) System.out.print("Enter TEXT COLOR #" + (i + 1) + ": ");
                    else System.out.print("Enter BACKGROUND COLOR #" + (i + 1) + ": ");

                    inputWords[i] = kb.nextLine().trim();
                }

                boolean correct = true;
                for (int i = 0; i < round; i++) {
                    if ((checkType[i] == 1 && !inputWords[i].equalsIgnoreCase(sequence[i])) ||
                        (checkType[i] == 2 && !inputWords[i].equalsIgnoreCase(textColors[i])) ||
                        (checkType[i] == 3 && !inputWords[i].equalsIgnoreCase(bgColors[i]))) {
                        correct = false;
                    }
                }

                if (!correct) {
                    System.out.println("You lost! Correct sequence:");
                    for (int i = 0; i < round; i++) {
                        Colors.print(sequence[i], "BRIGHT_" + textColors[i], "BG_" + bgColors[i]);
                        System.out.print(" [" + textColors[i] + "] {" + bgColors[i] + "}\n");
                    }
                    break outer3;
                } else {
                    System.out.println("Correct! Next round.\n");
                    round++;
                }
            }
        }

        else {
            System.out.println("Not a valid difficulty.");
        }
    }

    public static void printArray(String[] arr) {
        for (int i = 0; i < arr.length; i++) System.out.print(arr[i] + " ");
        System.out.println();
    }

    public static String getColorWord(String[] colors) {
        int rand = (int)(Math.random() * colors.length);
        return colors[rand];
    }
    public static void delay(int count) {
        for (int i = 0; i < count; i++) {
            System.out.print((count - i) + " ");
            try { Thread.sleep(1000); } catch (InterruptedException e) {}
        }
        System.out.println();
    }
    public static void clearScreen() {
        for (int i = 0; i < 50; i++) System.out.println();
    }
}