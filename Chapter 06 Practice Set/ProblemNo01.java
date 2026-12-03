// package Chapter 06 Practice Set;

public class ProblemNo01 {
    public static void main(String[] args){

        // Write your code here!

        float[] marks = {50.5f,40.6f,30.7f,30.8f,20.9f,10.10f};
        float sum = 0;
        for( float element : marks){
            sum = sum +element;

        }

        System.out.println("The value of sum is : " + sum);
    }
}
