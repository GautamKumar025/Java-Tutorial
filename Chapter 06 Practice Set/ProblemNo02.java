// package Chapter 06 Practice Set;

public class ProblemNo02 {
    public static void main(String[] args){

        // Write your code here!

        int[] marks = {100,90,80,70,60,50,40,30,20,10,};
        int num = 101;
        boolean isInArray = false;
        for(float element:marks){
            if(num == element)
            isInArray = true;
            break;


        }

        if(isInArray){

            System.out.println("The value is present in the array");

        }

        else{

            System.out.println("The value is not present in the array");

        }
    }
}
