// package Chapter 04 Practice Set;

import java.util.Scanner;

public class ProblemNo05 {
    public static void main(String[] args){

        // Write your code here!

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your url");
        String website = sc.next();
        if(website.endsWith(".org")){
            System.out.println("This is an organizational website");
        }
        
        else if(website.endsWith(".com")){
            System.out.println("This is an Commercial website");
        }

        else if(website.endsWith(".in")){
            System.out.println("This is an Indian websites");
        }
    
    sc.close();

    System.out.println("Thanks for solving problem no 06");

    }

}
