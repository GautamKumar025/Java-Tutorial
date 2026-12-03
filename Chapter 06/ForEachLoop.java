// package Chapter 06;

public class ForEachLoop {
    public static void main(String[] args){

        // Write your code here!

        int[] marks = new int[4];
        marks[0] = 01;
        marks[1] = 02;
        marks[2] = 03;
        marks[3] = 04;

        // Displaying the array[For each loop]

        System.out.println("Using for each loop:");
        for(int element : marks){
            System.out.println(element);
            System.out.println();
        }


    }

}
