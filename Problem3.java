 import java.util.Scanner;
public class Problem3 {
    public static Scanner scanner = new Scanner(System.in);
    public static String getInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
    
    public static int getIntInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextInt();
    }
    public static String compare(int methodGuess, int methodSecret){
        if(methodGuess > methodSecret){
            return "too high";
        }else if (methodGuess < methodSecret){
            return "too low";
        }else{
            return "You Got It!";
        }

    }







    public static void main(String[] args){
        System.out.println("Problem 3");
        int guess = 0;
        int secretNum = 67;
        while(guess != secretNum){
            guess = getIntInput("guess the number: ");
            System.out.println(compare(guess,secretNum));

        }

    }


}