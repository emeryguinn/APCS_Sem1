/* 
    Lecture note example - Methods
*/
import java.util.Scanner;
class LectureMethod{
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Input your first #");
        int x = sc.nextInt();
        System.out.println("Input your second #");
        int y = sc.nextInt();
        
        int xSquared = squared(x);
        System.out.println(squared(x));
        
        System.out.println(absolute(x));
        System.out.println(absolute(y));
        
	}
	public static int squared(int a){
	    return a * a;
	}
	
	public static int absolute(int a){
	    if(a < 0){
	        return a * (-1);
	    }
	    else{
	        return a;
	    }
	}
}