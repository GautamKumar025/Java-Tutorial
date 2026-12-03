// package Chapter 06 Practice Set;

public class ProblemNo05 {
    public static void main(String[] args){
        
        // Write your code here!

        int[] arr = {100,200,300,400,500};
        int max = 0;
        for(int e: arr){
            if(e > max){
                max = e;

            }
           
        }
        System.out.println("The value of maxinum element in the array : " + max );
    }
}
