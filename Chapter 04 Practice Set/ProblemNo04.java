// package Chapter 04 Practice Set;
import java.util.Scanner;

public class ProblemNo04 {
    public static void main(String[] args){
        
        // Write your code here!

        int day;

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number (1-7) : ");
        day = sc.nextInt();
        switch(day){
            case 1:
                System.out.println("Monday");
                break;
        }

        switch(day){
            case 2:
                System.out.println("Tuesday");
                break;
        }

        switch(day){
            case 3:
                System.out.println("wednesday");
                break;
        }

        switch(day){
            case 4:
                System.out.println("Thursday");
            break;
            
        }

        switch(day){
            case 5:
                System.out.println("Friday");
                break;
        }

        switch(day){
            case 6:
                System.out.println("Saturday");
                break;
        }

        switch(day){
            case 7:
                System.out.println("Sunday");
                break;

            default:
                System.out.println("Invalid input! please enter a number between 1 to 7 ");   
        }

                    
    System.out.println("Thanks for solve problem no 04");   
    
    sc.close();

    }

}
