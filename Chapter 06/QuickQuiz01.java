// package Chapter 06;

public class QuickQuiz01 {
    public static void main(String[] args){

        // Write your code here!

        int[] marks = new int[3];

        marks[0] = 01;
        marks[1] = 02;
        marks[2] = 03;

        // QuickQuiz01 : Displaying the 2-D array in reverse order(for loop)

        for(int i = marks.length - 1; i >= 0; i--){
            System.out.println(i);
        }

    }
}
