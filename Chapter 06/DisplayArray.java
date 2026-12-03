// package Chapter 06;

public class DisplayArray {
    public static void main(String[] args){

        // Write your code here!

        int[] marks = new int[5];
        marks[0] = 01;
        marks[1] = 02;
        marks[2] = 03;
        marks[3] = 04;
        marks[4] = 05;

        // Display the array[Naive Way]

        System.out.println(marks[0]);
        System.out.println(marks[1]);
        System.out.println(marks[2]);
        System.out.println(marks[3]);
        System.out.println(marks[4]);

        // Display the array using for loops

        System.out.println("Using for loops:");
        for(int i = 0; i <= marks.length; i++){
            System.out.println(i);
        }


    }

}
