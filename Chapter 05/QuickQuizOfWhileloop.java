// package Chapter 05;

public class QuickQuizOfWhileloop {
    public static void main(String[] args){

        // Write your code here!
        
        int starts = 100;
        int ends = 200;
        int currentNumbers = starts;

        System.out.println("Nature number from " + starts + " to " + ends + ":");

        while(currentNumbers <= ends){
            System.out.println(currentNumbers + " ");
            currentNumbers++;
        }

        System.out.println(); // Moves cursor to a clean new line after output

    }
    
}
