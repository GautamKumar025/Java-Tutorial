// package Chapter 06 Practice Set;

public class ProblemNo04 {
    public static void main(String[] args){

        // Write your code here!

        int [] arr = {10,20,30,40,50,};
        int l = arr.length;
        int n = Math.floorDiv(l,2);
        int temp;

        for(int i = 0; i < n; i++){
            // Swap a[i] and a[l-1-i]
            // a b temp
            // |4| |3| ||
            temp = arr[i];
            arr[i] = arr[l-1-i];
             arr[l-i-1] = temp;

        }

        for(int element: arr){
            System.out.print(element + " ");
        }
        System.out.println("Thanks for solving problem no 05");
    }
}
