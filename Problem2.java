import java.util.Scanner;
public class Problem2 {
    public static Scanner scanner = new Scanner(System.in);
    public static String getInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
    
    public static int getIntInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextInt();
    }
    public static float averageThree(int num1, int num2, int num3){
        return (num1 + num2 + num3)/3;

    };
    public static String letterGrade(float numGrade){
        if (numGrade >= 90){
            return "A";
        }
        else if (numGrade >= 80){
            return "B";
        }
        else if (numGrade >= 70){
            return "C";
        }
        else if (numGrade >= 60){
            return "D";
        }else{
            return "F";
        }

        
    }









    public static void main(String[] args){
        System.out.println("Problem 2");
        int grade1 = getIntInput("Enter first grade: ");
        int grade2 = getIntInput("Enter second grade: ");
        int grade3 = getIntInput("Enter third grade: ");
        System.out.println("You earned a(n) "+ letterGrade(averageThree(grade1,grade2,grade3)));




    }

}
