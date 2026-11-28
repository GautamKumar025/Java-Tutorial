// package Chapter 04;

import java.util.Scanner;


public class Else_if_statement {
    public static void main(String[] args){

        // Write your code here!

        int age;
        System.out.println("Enter your age!:");
        Scanner sc = new Scanner(System.in);
        age = sc.nextInt();

        if(age > 60){

            System.out.println("You are exprinced men!");

        }
        else if(age > 45){

            System.out.println("You are semi-exprinced men!");
        }
        else if(age > 35){

            System.out.println("You are semi-exprinced men!");

        }
        else{

            System.out.println("You are not exprinced men!");

        }

    }

}
