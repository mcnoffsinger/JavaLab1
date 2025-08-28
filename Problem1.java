 import java.util.Scanner;
public class Problem1 {
    public static Scanner scanner = new Scanner(System.in);
    public static String getInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
    
    public static int getIntInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextInt();
    }


    /*
     * Convert
     * @param userNumber
     * returns an int
     * converts a number from F to C
     * 
     * Just style guideline practice
     * 
     */
    public static int Convert(int userNumber){
        return (userNumber - 32) * 5 / 9;

    };

    public static void main(String[] args){
        System.out.println("Problem 1");
        int numberInput = getIntInput("Enter a whole number that is a fahrenheit temperature: ");
        System.out.println(Convert(numberInput));
        
    };
}


/*Reflection Questions
 * 
 * 1. 
 * Remembering the semicolon and remembering what datatypes I put for each variable. 
 * Before, I could just pass anything in and it would figure it out, this time I had to specify what the methods returned.
 * I was able to figure out wile loops without looking it up thanks to javascript.
 * else if is far inferior to elif.
 * 
 * 2.
 * I did not need AI assistance, but I made use of my fellow students when I had to check if I could use integer division.
 * 
 * 3.
 * Using brackets and semicolons instead of indentation is more tedious, but makes debugging and changing code way easier.
 * Making everything an object makes more sense to me honestly
 * Having some htings object sand some things not in python was a little weird
 */