// package Chapter 04;


// import java.util.Scanner;

// public class Switch_Case_Control_Instrunction {
//     public static void main(String[] args){

//         // 1.Write your code here!

//         System.out.println("for Switch case control instruncton perform!");

//         int age;
//         System.out.println("Enter your age!");
//         Scanner sc = new Scanner(System.in);
//         age = sc.nextInt();
   

//         switch(age){
//             case 18:
//                 System.out.println("You are going to become an Adult boy!");
//                 break;

//                 case 21:
//                     System.out.println("You are going to join a job!");
//                     break;

//                 case 60:
//                     System.out.println("You are going to retired!");
//                     break;

//                 default:
//                     System.out.println("Enjoy your life!");
                   
//         }

//         System.out.println("Thanks for your java coures!");

//         // 2. Write your code here!

        

//     }
// }

// import java.util.Scanner;

// public class Switch_Case_Control_Instrunction {
//     public static void main(String[] args) {

//         // 2. write your code here!

//         Scanner sc = new Scanner(System.in);

//         System.out.println("Enter day code (U=Sun, M=Mon, T=Tue, W=Wed, H=Thu, F=Fri, S=Sat):");
//         // Read the first character from user input
//         char var = sc.next().charAt(0);

//         // Convert lowercase input to uppercase so both 'm' and 'M' work
//         switch (Character.toUpperCase(var)) {
//             case 'U':
//                 System.out.println("Sunday!");
//                 break;
//             case 'M':
//                 System.out.println("Monday!");
//                 break;
//             case 'T':
//                 System.out.println("Tuesday!");
//                 break;
//             case 'W':
//                 System.out.println("Wednesday!");
//                 break;
//             case 'H':
//                 System.out.println("Thursday!");
//                 break;
//             case 'F':
//                 System.out.println("Friday!");
//                 break;
//             case 'S':
//                 System.out.println("Saturday!");
//                 break;
//             default:
//                 System.out.println("Invalid character entered!");
//                 break;
//         }

//         sc.close();
//     }
// }


import java.util.Scanner;

public class SwitchStringExample {
    public static void main(String[] args) {

        // 3 .Write your code here!
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name: ");
        String str = sc.nextLine().trim();

        switch (str.toLowerCase()) {
            case "gautam":
                System.out.println("You are going to become an Adult boy");
                break;

            case "captain":
                System.out.println("You are going to join a job");
                break;

            case "gaurav":
                System.out.println("You are going to get retired");
                break;

            default:
                System.out.println("Enjoy your life");
                break;
        }

        sc.close();
    }
}