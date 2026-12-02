// package Chapter 05 Practice Set;

public class ProblemNo05 {
    public static void main(String[] args){

        // Write your code here!

        int n = 5;
        // what is factorial n = n * n-1 * n-2.....1

        // 5! = 5*4*3*2*1 = 120
        int i = 1;
        int factorial = 1;
        while(i <= n){
            factorial *= i;
            i++;
        }
        System.out.println(factorial);

        System.out.println("Thanks for solving problem no 05");

    }
    
}
