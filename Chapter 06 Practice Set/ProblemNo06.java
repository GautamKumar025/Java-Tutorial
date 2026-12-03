// package Chapter 06 Practice Set;

public class ProblemNo06 {
    public static void main(String[] args){

        // Write your code here!

        boolean isSorted = true;
        int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                isSorted = false;
                break;
            }
        }
        if (isSorted) {
            System.out.println("The Arrayn is sorted:");
        } else {
            System.out.println("The Array is not sorted:");
        }
        System.out.println("Thanks for solving problem no 07:");
    }
}
