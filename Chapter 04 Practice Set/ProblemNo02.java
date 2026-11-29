// package Chapter 04 Practice Set;
import java.util.Scanner;

public class ProblemNo02 {
    public static void main(String[] args){

        // Write your code here!

        byte m1, m2, m3;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your marks in Physics : ");
        m1 = sc.nextByte();

        System.out.print("Enter your marks in Chemistry : ");
        m2 = sc.nextByte();

        System.out.print("Enter your marks in Maths : ");
        m3 = sc.nextByte();

        float avg = (m1+m2+m3)/3.0f;
        if(avg >= 40 && m1 >= 33 && m2 >= 33 && m3 >= 33){
            System.out.println("Congratulation, You hava been promoted for next class");
        }

        else{
            System.out.println("Sorry, You have been not promoted for next class");
        }
 
       
        System.out.println("Thanks for slove problem no:02");
    }
}
