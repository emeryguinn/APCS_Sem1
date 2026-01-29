/*
   * Author:
   * Date:
   * Collaborator(s):
*/
import java.util.Scanner;

class starter {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter a sentence: ");
        String sen = sc.nextLine();
        String word = "";
        String pigWord = "";
        for(int i = 0; i < sen.length(); i++){
            String current = sen.substring(i, i + 1);
            if(!current.equals(" ")){
                word += current;
            } else {    
                if(!word.equals("")){
                    pigWord += translate(word) + " ";
                    word = "";    
                }
            }
        }
        if(!word.equals("")){
            pigWord += translate(word);
        }
        System.out.print("Translation: ");
        System.out.println(pigWord);
    }
    public static String translate(String word){
        String firstLetter = word.substring(0,1).toLowerCase();
        if("aeiou".indexOf(firstLetter) != -1){
            return word + "way";
        } else {
            return word.substring(1) + firstLetter + "ay";
        }
    }
}